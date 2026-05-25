package com.restaurant.ex5.repository;

import com.restaurant.ex5.entity.AccountBalance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountBalanceRepository
        extends JpaRepository<AccountBalance, String> {
}