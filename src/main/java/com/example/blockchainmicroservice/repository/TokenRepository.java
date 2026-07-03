package com.example.blockchainmicroservice.repository;

import com.example.blockchainmicroservice.model.TokenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TokenRepository extends JpaRepository<TokenEntity, Long> {

    Optional<TokenEntity> findByContractAddressIgnoreCase(String contractAddress);
}