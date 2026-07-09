package com.example.blockchainmicroservice.dto;

import java.math.BigDecimal;

public class TransferRequest {

    private String senderAddress;
    private String toAddress;
    private BigDecimal amount;

    public String getSenderAddress() {
        return senderAddress;
    }

    public String getToAddress() {
        return toAddress;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setSenderAddress(String senderAddress) {
        this.senderAddress = senderAddress;
    }

    public void setToAddress(String toAddress) {
        this.toAddress = toAddress;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}