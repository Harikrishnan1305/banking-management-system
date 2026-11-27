package com.example.demowithbank.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demowithbank.entity.*;

public interface TransactionRepo extends JpaRepository< Transaction, Integer > {

}
