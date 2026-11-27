package com.example.demowithbank.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demowithbank.entity.Account;

public interface AccountRepo extends JpaRepository< Account, Integer > {

}
