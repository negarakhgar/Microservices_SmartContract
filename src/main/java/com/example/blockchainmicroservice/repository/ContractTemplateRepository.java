package com.example.blockchainmicroservice.repository;

import com.example.blockchainmicroservice.model.ContractTemplateEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContractTemplateRepository extends JpaRepository<ContractTemplateEntity, Long> {
}