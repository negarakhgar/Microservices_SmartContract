package com.example.blockchainmicroservice.repository;

import com.example.blockchainmicroservice.model.ContractDeploymentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContractDeploymentRepository extends JpaRepository<ContractDeploymentEntity, Long> {
}