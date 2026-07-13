package com.example.blockchainmicroservice.model;

import jakarta.persistence.*;

@Entity
@Table(name = "contract_templates")
public class ContractTemplateEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String contractName;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String abi;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String bytecode;

    public Long getId() {
        return id;
    }

    public String getContractName() {
        return contractName;
    }

    public String getAbi() {
        return abi;
    }

    public String getBytecode() {
        return bytecode;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setContractName(String contractName) {
        this.contractName = contractName;
    }

    public void setAbi(String abi) {
        this.abi = abi;
    }

    public void setBytecode(String bytecode) {
        this.bytecode = bytecode;
    }
}