package com.vv.app.repository;
import com.vv.app.model.SavingsGoal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface SavingsGoalRepository extends JpaRepository<SavingsGoal, Long> {}
