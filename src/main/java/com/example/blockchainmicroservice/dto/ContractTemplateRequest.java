package com.example.blockchainmicroservice.dto;

import com.fasterxml.jackson.databind.JsonNode;

public class ContractTemplateRequest {

    private String contractName;
    private JsonNode abi;
    private String bytecode;

    public String getContractName() {
        return contractName;
    }

    public JsonNode getAbi() {
        return abi;
    }

    public String getBytecode() {
        return bytecode;
    }

    public void setContractName(String contractName) {
        this.contractName = contractName;
    }

    public void setAbi(JsonNode abi) {
        this.abi = abi;
    }

    public void setBytecode(String bytecode) {
        this.bytecode = bytecode;
    }
}