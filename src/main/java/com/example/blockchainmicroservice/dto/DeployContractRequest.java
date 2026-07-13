package com.example.blockchainmicroservice.dto;

import java.math.BigInteger;

public class DeployContractRequest {

    private String deployerAddress;
    private BigInteger initialSupply;

    public String getDeployerAddress() {
        return deployerAddress;
    }

    public BigInteger getInitialSupply() {
        return initialSupply;
    }

    public void setDeployerAddress(String deployerAddress) {
        this.deployerAddress = deployerAddress;
    }

    public void setInitialSupply(BigInteger initialSupply) {
        this.initialSupply = initialSupply;
    }
}