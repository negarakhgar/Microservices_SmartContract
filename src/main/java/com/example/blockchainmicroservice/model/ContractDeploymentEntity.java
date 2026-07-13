package com.example.blockchainmicroservice.model;

import jakarta.persistence.*;

@Entity
@Table(name = "contract_deployments")
public class ContractDeploymentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long templateId;

    private String deployerAddress;

    private String contractAddress;

    private String transactionHash;

    private String initialSupply;

    public Long getId() {
        return id;
    }

    public Long getTemplateId() {
        return templateId;
    }

    public String getDeployerAddress() {
        return deployerAddress;
    }

    public String getContractAddress() {
        return contractAddress;
    }

    public String getTransactionHash() {
        return transactionHash;
    }

    public String getInitialSupply() {
        return initialSupply;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTemplateId(Long templateId) {
        this.templateId = templateId;
    }

    public void setDeployerAddress(String deployerAddress) {
        this.deployerAddress = deployerAddress;
    }

    public void setContractAddress(String contractAddress) {
        this.contractAddress = contractAddress;
    }

    public void setTransactionHash(String transactionHash) {
        this.transactionHash = transactionHash;
    }

    public void setInitialSupply(String initialSupply) {
        this.initialSupply = initialSupply;
    }
}