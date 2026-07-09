package com.example.blockchainmicroservice.dto;

import java.math.BigDecimal;

public class ApproveRequest {

    private String senderAddress;
    private String spenderAddress;
    private BigDecimal amount;

    public String getSenderAddress() {
        return senderAddress;
    }

    public String getSpenderAddress() {
        return spenderAddress;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setSenderAddress(String senderAddress) {
        this.senderAddress = senderAddress;
    }

    public void setSpenderAddress(String spenderAddress) {
        this.spenderAddress = spenderAddress;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}