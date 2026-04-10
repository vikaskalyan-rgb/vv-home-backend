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
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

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

    @Autowired private ExpenseRepository    expenseRepo;
    @Autowired private IncomeRepository     incomeRepo;
    @Autowired private SavingsGoalRepository savingsRepo;
    @Autowired private BillRepository       billRepo;
    @Autowired private MilkLogRepository    milkLogRepo;
    @Autowired private MilkSettingsRepository milkSettingsRepo;
    @Autowired private MaidLogRepository    maidLogRepo;

    @GetMapping
    public Map<String, Object> getDashboard(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {

        LocalDate today = LocalDate.now();

        // Default to current month if no range provided
        LocalDate rangeStart = (from != null) ? from : today.with(TemporalAdjusters.firstDayOfMonth());
        LocalDate rangeEnd   = (to   != null) ? to   : today.with(TemporalAdjusters.lastDayOfMonth());

        // ── Income per person ──
        BigDecimal vikasIncome  = incomeRepo.sumByPersonAndDateRange("Vikas",  rangeStart, rangeEnd);
        BigDecimal varshaIncome = incomeRepo.sumByPersonAndDateRange("Varsha", rangeStart, rangeEnd);
        // Use direct sum for total (handles entries with null/mismatched person)
        BigDecimal totalIncome  = incomeRepo.sumByDateRange(rangeStart, rangeEnd);

        // ── Expenses per person ──
        BigDecimal vikasExpenses  = expenseRepo.sumByPersonAndDateRange("Vikas",  rangeStart, rangeEnd);
        BigDecimal varshaExpenses = expenseRepo.sumByPersonAndDateRange("Varsha", rangeStart, rangeEnd);
        BigDecimal totalExpenses  = vikasExpenses.add(varshaExpenses);

        // ── Per-person savings ──
        BigDecimal vikasSavings  = vikasIncome.subtract(vikasExpenses);
        BigDecimal varshaSavings = varshaIncome.subtract(varshaExpenses);

        // ── Milk (always current month for billing accuracy) ──
        YearMonth ym = YearMonth.of(today.getYear(), today.getMonthValue());
        List<MilkLog> milkLogs = milkLogRepo.findByDateBetween(ym.atDay(1), ym.atEndOfMonth());
        MilkSettings ms = milkSettingsRepo.findById(1L).orElse(new MilkSettings());
        int totalPackets = milkLogs.stream()
                .filter(MilkLog::isDelivered)
                .mapToInt(MilkLog::getPackets)
                .sum();
        BigDecimal milkCost = ms.getPricePerPacket().multiply(BigDecimal.valueOf(totalPackets));

        // ── Maid (within range) ──
        List<MaidLog> maidLogs = maidLogRepo.findByDateBetween(rangeStart, rangeEnd);
        long maidPresent = maidLogs.stream().filter(MaidLog::isPresent).count();
        long maidAbsent  = maidLogs.stream().filter(l -> !l.isPresent()).count();

        // ── Savings goals ──
        List<SavingsGoal> goals = savingsRepo.findAll();
        List<Map<String, Object>> savingsGoals = goals.stream().map(g -> {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("name",    g.getName());
            m.put("target",  g.getTarget());
            m.put("current", g.getCurrent());
            return m;
        }).toList();

        // ── Recent expenses (within range, last 5) ──
        List<Expense> recent = expenseRepo.findByDateRange(rangeStart, rangeEnd)
                .stream().limit(5).toList();

        // ── Upcoming bills (always show regardless of range) ──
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
        // Totals
        result.put("totalIncome",     totalIncome);
        result.put("totalExpenses",   totalExpenses);
        result.put("totalSavings",    totalIncome.subtract(totalExpenses));
        // Vikas
        result.put("vikasIncome",     vikasIncome);
        result.put("vikasExpenses",   vikasExpenses);
        result.put("vikasSavings",    vikasSavings);
        // Varsha
        result.put("varshaIncome",    varshaIncome);
        result.put("varshaExpenses",  varshaExpenses);
        result.put("varshaSavings",   varshaSavings);
        // Other
        result.put("milkThisMonth",   milkCost);
        result.put("maidDaysPresent", maidPresent);
        result.put("maidDaysAbsent",  maidAbsent);
        result.put("savingsGoals",    savingsGoals);
        result.put("recentExpenses",  recent);
        result.put("upcomingBills",   billSummary);
        result.put("rangeStart",      rangeStart.toString());
        result.put("rangeEnd",        rangeEnd.toString());
        return result;
    }
}