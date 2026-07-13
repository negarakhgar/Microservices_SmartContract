package com.example.blockchainmicroservice.dto;

public class DeployContractResponse {

    private String contractAddress;
    private String transactionHash;

    public DeployContractResponse(String contractAddress, String transactionHash) {
        this.contractAddress = contractAddress;
        this.transactionHash = transactionHash;
    }

    public String getContractAddress() {
        return contractAddress;
    }

    public String getTransactionHash() {
        return transactionHash;
    }
}