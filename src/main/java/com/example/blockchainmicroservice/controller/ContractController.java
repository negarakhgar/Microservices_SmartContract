package com.example.blockchainmicroservice.controller;

import com.example.blockchainmicroservice.dto.ContractTemplateRequest;
import com.example.blockchainmicroservice.dto.DeployContractRequest;
import com.example.blockchainmicroservice.dto.DeployContractResponse;
import com.example.blockchainmicroservice.model.ContractTemplateEntity;
import com.example.blockchainmicroservice.repository.ContractTemplateRepository;
import com.example.blockchainmicroservice.service.ContractDeploymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contracts")
public class ContractController {

    private final ContractTemplateRepository contractTemplateRepository;
    private final ContractDeploymentService contractDeploymentService;

    public ContractController(
            ContractTemplateRepository contractTemplateRepository,
            ContractDeploymentService contractDeploymentService
    ) {
        this.contractTemplateRepository = contractTemplateRepository;
        this.contractDeploymentService = contractDeploymentService;
    }

    @PostMapping("/templates")
    public ContractTemplateEntity saveContractTemplate(@RequestBody ContractTemplateRequest request) {

        ContractTemplateEntity template = new ContractTemplateEntity();
        template.setContractName(request.getContractName());
        template.setAbi(request.getAbi().toString());
        template.setBytecode(request.getBytecode());

        return contractTemplateRepository.save(template);
    }

    @PostMapping("/templates/{templateId}/deploy")
    public DeployContractResponse deployContract(
            @PathVariable Long templateId,
            @RequestBody DeployContractRequest request
    ) throws Exception {
        return contractDeploymentService.deployContract(templateId, request);
    }
}