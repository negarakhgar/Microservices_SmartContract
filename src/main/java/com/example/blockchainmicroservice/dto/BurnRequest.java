package com.example.blockchainmicroservice.dto;

import java.math.BigDecimal;

public class BurnRequest {

    private String senderAddress;
    private BigDecimal amount;

    public String getSenderAddress() {
        return senderAddress;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setSenderAddress(String senderAddress) {
        this.senderAddress = senderAddress;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}