package com.example.blockchainmicroservice.repository;

import com.example.blockchainmicroservice.model.WalletEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WalletRepository extends JpaRepository<WalletEntity, Long> {

    Optional<WalletEntity> findByAddressIgnoreCase(String address);
}