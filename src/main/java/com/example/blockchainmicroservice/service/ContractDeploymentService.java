package com.example.blockchainmicroservice.service;

import com.example.blockchainmicroservice.dto.DeployContractRequest;
import com.example.blockchainmicroservice.dto.DeployContractResponse;
import com.example.blockchainmicroservice.model.ContractDeploymentEntity;
import com.example.blockchainmicroservice.model.ContractTemplateEntity;
import com.example.blockchainmicroservice.repository.ContractDeploymentRepository;
import com.example.blockchainmicroservice.repository.ContractTemplateRepository;
import org.springframework.stereotype.Service;
import org.web3j.abi.TypeEncoder;
import org.web3j.abi.datatypes.generated.Uint256;
import org.web3j.crypto.Credentials;
import org.web3j.crypto.RawTransaction;
import org.web3j.crypto.TransactionEncoder;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.DefaultBlockParameterName;
import org.web3j.protocol.core.methods.response.EthSendTransaction;
import org.web3j.protocol.core.methods.response.TransactionReceipt;
import org.web3j.tx.response.PollingTransactionReceiptProcessor;
import org.web3j.utils.Numeric;

import java.math.BigInteger;

@Service
public class ContractDeploymentService {

    private final Web3j web3j;
    private final WalletService walletService;
    private final ContractTemplateRepository contractTemplateRepository;
    private final ContractDeploymentRepository contractDeploymentRepository;

    private static final long SEPOLIA_CHAIN_ID = 11155111L;

    public ContractDeploymentService(
            Web3j web3j,
            WalletService walletService,
            ContractTemplateRepository contractTemplateRepository,
            ContractDeploymentRepository contractDeploymentRepository
    ) {
        this.web3j = web3j;
        this.walletService = walletService;
        this.contractTemplateRepository = contractTemplateRepository;
        this.contractDeploymentRepository = contractDeploymentRepository;
    }

    public DeployContractResponse deployContract(Long templateId, DeployContractRequest request) throws Exception {

        ContractTemplateEntity template = contractTemplateRepository.findById(templateId)
                .orElseThrow(() -> new RuntimeException("Contract template not found"));

        String privateKey = walletService.getPrivateKeyByAddress(request.getDeployerAddress());
        Credentials credentials = Credentials.create(privateKey);

        String bytecode = template.getBytecode();

        if (!bytecode.startsWith("0x")) {
            bytecode = "0x" + bytecode;
        }

        String encodedConstructor = TypeEncoder.encode(new Uint256(request.getInitialSupply()));

        String deploymentData = bytecode + encodedConstructor;

        BigInteger nonce = web3j.ethGetTransactionCount(
                credentials.getAddress(),
                DefaultBlockParameterName.LATEST
        ).send().getTransactionCount();

        BigInteger gasPrice = web3j.ethGasPrice()
                .send()
                .getGasPrice();

        BigInteger gasLimit = BigInteger.valueOf(3_000_000);

        RawTransaction rawTransaction = RawTransaction.createContractTransaction(
                nonce,
                gasPrice,
                gasLimit,
                BigInteger.ZERO,
                deploymentData
        );

        byte[] signedMessage = TransactionEncoder.signMessage(
                rawTransaction,
                SEPOLIA_CHAIN_ID,
                credentials
        );

        String hexValue = Numeric.toHexString(signedMessage);

        EthSendTransaction ethSendTransaction = web3j.ethSendRawTransaction(hexValue).send();

        if (ethSendTransaction.hasError()) {
            throw new RuntimeException(ethSendTransaction.getError().getMessage());
        }

        String transactionHash = ethSendTransaction.getTransactionHash();

        PollingTransactionReceiptProcessor receiptProcessor =
                new PollingTransactionReceiptProcessor(web3j, 15000, 40);

        TransactionReceipt receipt = receiptProcessor.waitForTransactionReceipt(transactionHash);

        String contractAddress = receipt.getContractAddress();

        ContractDeploymentEntity deployment = new ContractDeploymentEntity();
        deployment.setTemplateId(templateId);
        deployment.setDeployerAddress(credentials.getAddress());
        deployment.setInitialSupply(request.getInitialSupply().toString());
        deployment.setTransactionHash(transactionHash);
        deployment.setContractAddress(contractAddress);

        contractDeploymentRepository.save(deployment);

        return new DeployContractResponse(contractAddress, transactionHash);
    }
}