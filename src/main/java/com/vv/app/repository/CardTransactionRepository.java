package com.vv.app.repository;

import com.vv.app.model.CardTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CardTransactionRepository extends JpaRepository<CardTransaction, Long> {

    List<CardTransaction> findByCardIdOrderByDateDesc(Long cardId);

    List<CardTransaction> findByCardIdAndBillCycleOrderByDateDesc(Long cardId, String billCycle);

    @Query("SELECT t FROM CardTransaction t WHERE t.cardId = :cardId AND t.billPaid = false ORDER BY t.date DESC")
    List<CardTransaction> findUnpaidByCardId(@Param("cardId") Long cardId);

    @Query("SELECT DISTINCT t.billCycle FROM CardTransaction t WHERE t.cardId = :cardId ORDER BY t.billCycle DESC")
    List<String> findDistinctBillCyclesByCardId(@Param("cardId") Long cardId);

    // For summary: all unpaid transactions across all credit cards for an owner
    @Query("SELECT t FROM CardTransaction t WHERE t.owner = :owner AND t.billPaid = false ORDER BY t.date DESC")
    List<CardTransaction> findUnpaidByOwner(@Param("owner") String owner);
}