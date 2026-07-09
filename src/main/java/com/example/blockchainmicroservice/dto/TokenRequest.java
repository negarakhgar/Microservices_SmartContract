package com.example.blockchainmicroservice.dto;

public class TokenRequest {

    private String name;
    private String symbol;
    private String contractAddress;

    public String getName() {
        return name;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getContractAddress() {
        return contractAddress;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public void setContractAddress(String contractAddress) {
        this.contractAddress = contractAddress;
    }
}