package com.vv.app.controller;

import com.vv.app.model.Bill;
import com.vv.app.model.Expense;
import com.vv.app.model.MaidLog;
import com.vv.app.model.MilkLog;
import com.vv.app.model.MilkSettings;
import com.vv.app.model.SavingsGoal;
import com.vv.app.repository.BillRepository;
import com.vv.app.repository.ExpenseRepository;
import com.vv.app.repository.IncomeRepository;
import com.vv.app.repository.MaidLogRepository;
import com.vv.app.repository.MilkLogRepository;
import com.vv.app.repository.MilkSettingsRepository;
import com.vv.app.repository.SavingsGoalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired private ExpenseRepository expenseRepo;
    @Autowired private IncomeRepository incomeRepo;
    @Autowired private SavingsGoalRepository savingsRepo;
    @Autowired private BillRepository billRepo;
    @Autowired private MilkLogRepository milkLogRepo;
    @Autowired private MilkSettingsRepository milkSettingsRepo;
    @Autowired private MaidLogRepository maidLogRepo;

    @GetMapping
    public Map<String, Object> getDashboard() {
        LocalDate today = LocalDate.now();
        LocalDate monthStart = today.with(TemporalAdjusters.firstDayOfMonth());
        LocalDate monthEnd   = today.with(TemporalAdjusters.lastDayOfMonth());

        // Income & Expenses
        BigDecimal totalIncome    = incomeRepo.sumByDateRange(monthStart, monthEnd);
        BigDecimal totalExpenses  = expenseRepo.sumByDateRange(monthStart, monthEnd);
        BigDecimal vikasExpenses  = expenseRepo.sumByPersonAndDateRange("Vikas", monthStart, monthEnd);
        BigDecimal varshaExpenses = expenseRepo.sumByPersonAndDateRange("Varsha", monthStart, monthEnd);

        // Milk
        YearMonth ym = YearMonth.of(today.getYear(), today.getMonthValue());
        List<MilkLog> milkLogs = milkLogRepo.findByDateBetweenOrderByDate(ym.atDay(1), ym.atEndOfMonth());
        MilkSettings ms = milkSettingsRepo.findById(1L).orElse(new MilkSettings());
        int totalPackets = milkLogs.stream()
                .filter(MilkLog::isDelivered)
                .mapToInt(MilkLog::getPackets)
                .sum();
        BigDecimal milkCost = ms.getPricePerPacket().multiply(BigDecimal.valueOf(totalPackets));

        // Maid
        List<MaidLog> maidLogs   = maidLogRepo.findByDateBetweenOrderByDate(monthStart, monthEnd);
        long maidPresent = maidLogs.stream().filter(MaidLog::isPresent).count();
        long maidAbsent  = maidLogs.stream().filter(l -> !l.isPresent()).count();

        // Savings goals
        List<SavingsGoal> goals = savingsRepo.findAll();
        List<Map<String, Object>> savingsGoals = goals.stream().map(g -> {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("name",    g.getName());
            m.put("target",  g.getTarget());
            m.put("current", g.getCurrent());
            return m;
        }).toList();

        // Recent expenses (last 4)
        List<Expense> recent = expenseRepo.findAllByOrderByDateDescCreatedAtDesc()
                .stream().limit(4).toList();

        // Upcoming bills (unpaid, soonest first)
        List<Map<String, Object>> billSummary = billRepo.findAllByOrderByDueDateAsc()
                .stream()
                .filter(b -> !b.isPaid())
                .limit(5)
                .map(b -> {
                    long daysLeft = today.until(b.getDueDate(), ChronoUnit.DAYS);
                    Map<String, Object> m = new LinkedHashMap<>();
                    m.put("name",     b.getName());
                    m.put("amount",   b.getAmount());
                    m.put("dueDate",  b.getDueDate().toString());
                    m.put("daysLeft", daysLeft);
                    return m;
                }).toList();

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("totalIncome",     totalIncome);
        result.put("totalExpenses",   totalExpenses);
        result.put("totalSavings",    totalIncome.subtract(totalExpenses).max(BigDecimal.ZERO));
        result.put("vikasExpenses",   vikasExpenses);
        result.put("varshaExpenses",  varshaExpenses);
        result.put("milkThisMonth",   milkCost);
        result.put("maidDaysPresent", maidPresent);
        result.put("maidDaysAbsent",  maidAbsent);
        result.put("savingsGoals",    savingsGoals);
        result.put("recentExpenses",  recent);
        result.put("upcomingBills",   billSummary);
        return result;
    }
}
