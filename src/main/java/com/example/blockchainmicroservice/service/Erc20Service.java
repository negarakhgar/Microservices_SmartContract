package com.example.blockchainmicroservice.service;

import org.springframework.stereotype.Service;
import org.web3j.abi.FunctionEncoder;
import org.web3j.abi.FunctionReturnDecoder;
import org.web3j.abi.TypeReference;
import org.web3j.abi.datatypes.Address;
import org.web3j.abi.datatypes.Bool;
import org.web3j.abi.datatypes.Function;
import org.web3j.abi.datatypes.Type;
import org.web3j.abi.datatypes.Utf8String;
import org.web3j.abi.datatypes.generated.Uint8;
import org.web3j.abi.datatypes.generated.Uint256;
import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.DefaultBlockParameterName;
import org.web3j.protocol.core.methods.request.Transaction;
import org.web3j.protocol.core.methods.response.EthSendTransaction;
import org.web3j.protocol.core.methods.response.TransactionReceipt;
import org.web3j.tx.RawTransactionManager;
import org.web3j.tx.response.PollingTransactionReceiptProcessor;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

@Service
public class Erc20Service {

    private final Web3j web3j;
    private final WalletService walletService;

    private static final long SEPOLIA_CHAIN_ID = 11155111L;

    public Erc20Service(Web3j web3j, WalletService walletService) {
        this.web3j = web3j;
        this.walletService = walletService;
    }

    public String name(String tokenAddress) throws Exception {
        Function function = new Function(
                "name",
                List.of(),
                List.of(new TypeReference<Utf8String>() {})
        );

        return callStringFunction(tokenAddress, function);
    }

    public String symbol(String tokenAddress) throws Exception {
        Function function = new Function(
                "symbol",
                List.of(),
                List.of(new TypeReference<Utf8String>() {})
        );

        return callStringFunction(tokenAddress, function);
    }

    public BigInteger decimals(String tokenAddress) throws Exception {
        Function function = new Function(
                "decimals",
                List.of(),
                List.of(new TypeReference<Uint8>() {})
        );

        return callUintFunction(tokenAddress, function);
    }

    public BigDecimal totalSupply(String tokenAddress) throws Exception {
        Function function = new Function(
                "totalSupply",
                List.of(),
                List.of(new TypeReference<Uint256>() {})
        );

        BigInteger rawTotalSupply = callUintFunction(tokenAddress, function);
        BigInteger tokenDecimals = decimals(tokenAddress);

        return fromRawAmount(rawTotalSupply, tokenDecimals);
    }

    public BigDecimal balanceOf(String tokenAddress, String walletAddress) throws Exception {
        Function function = new Function(
                "balanceOf",
                List.of(new Address(walletAddress)),
                List.of(new TypeReference<Uint256>() {})
        );

        BigInteger rawBalance = callUintFunction(tokenAddress, function);
        BigInteger tokenDecimals = decimals(tokenAddress);

        return fromRawAmount(rawBalance, tokenDecimals);
    }

    public BigDecimal allowance(
            String tokenAddress,
            String ownerAddress,
            String spenderAddress
    ) throws Exception {
        Function function = new Function(
                "allowance",
                List.of(
                        new Address(ownerAddress),
                        new Address(spenderAddress)
                ),
                List.of(new TypeReference<Uint256>() {})
        );

        BigInteger rawAllowance = callUintFunction(tokenAddress, function);
        BigInteger tokenDecimals = decimals(tokenAddress);

        return fromRawAmount(rawAllowance, tokenDecimals);
    }

    public String transfer(
            String tokenAddress,
            String senderAddress,
            String toAddress,
            BigDecimal amount
    ) throws Exception {
        BigInteger amountInSmallestUnit = toRawAmount(tokenAddress, amount);

        Function function = new Function(
                "transfer",
                List.of(
                        new Address(toAddress),
                        new Uint256(amountInSmallestUnit)
                ),
                List.of(new TypeReference<Bool>() {})
        );

        return sendTransaction(tokenAddress, function, senderAddress);
    }

    public String approve(
            String tokenAddress,
            String senderAddress,
            String spenderAddress,
            BigDecimal amount
    ) throws Exception {
        BigInteger amountInSmallestUnit = toRawAmount(tokenAddress, amount);

        Function function = new Function(
                "approve",
                List.of(
                        new Address(spenderAddress),
                        new Uint256(amountInSmallestUnit)
                ),
                List.of(new TypeReference<Bool>() {})
        );

        return sendTransaction(tokenAddress, function, senderAddress);
    }

    public String transferFrom(
            String tokenAddress,
            String senderAddress,
            String fromAddress,
            String toAddress,
            BigDecimal amount
    ) throws Exception {
        BigInteger amountInSmallestUnit = toRawAmount(tokenAddress, amount);

        Function function = new Function(
                "transferFrom",
                List.of(
                        new Address(fromAddress),
                        new Address(toAddress),
                        new Uint256(amountInSmallestUnit)
                ),
                List.of(new TypeReference<Bool>() {})
        );

        return sendTransaction(tokenAddress, function, senderAddress);
    }

    private String callStringFunction(String contractAddress, Function function) throws Exception {
        List<Type> decoded = callFunction(contractAddress, function);

        return decoded.get(0).getValue().toString();
    }

    private BigInteger callUintFunction(String contractAddress, Function function) throws Exception {
        List<Type> decoded = callFunction(contractAddress, function);

        return (BigInteger) decoded.get(0).getValue();
    }

    private List<Type> callFunction(String contractAddress, Function function) throws Exception {
        String encodedFunction = FunctionEncoder.encode(function);

        var response = web3j.ethCall(
                Transaction.createEthCallTransaction(
                        null,
                        contractAddress,
                        encodedFunction
                ),
                DefaultBlockParameterName.LATEST
        ).send();

        if (response.hasError()) {
            throw new RuntimeException(response.getError().getMessage());
        }

        return FunctionReturnDecoder.decode(
                response.getValue(),
                function.getOutputParameters()
        );
    }

    private String sendTransaction(
            String tokenAddress,
            Function function,
            String senderAddress
    ) throws Exception {

        String encodedFunction = FunctionEncoder.encode(function);

        String privateKey = walletService.getPrivateKeyByAddress(senderAddress);

        Credentials credentials = Credentials.create(privateKey);

        System.out.println("Sender address from request: " + senderAddress);
        System.out.println("Backend wallet address from private key: " + credentials.getAddress());

        if (!credentials.getAddress().equalsIgnoreCase(senderAddress)) {
            throw new RuntimeException(
                    "Sender address does not match private key address. " +
                            "Sender: " + senderAddress +
                            ", Wallet from private key: " + credentials.getAddress()
            );
        }

        RawTransactionManager transactionManager =
                new RawTransactionManager(web3j, credentials, SEPOLIA_CHAIN_ID);

        BigInteger gasPrice = web3j.ethGasPrice()
                .send()
                .getGasPrice();

        BigInteger gasLimit = BigInteger.valueOf(200_000);

        EthSendTransaction transaction = transactionManager.sendTransaction(
                gasPrice,
                gasLimit,
                tokenAddress,
                encodedFunction,
                BigInteger.ZERO
        );

        if (transaction.hasError()) {
            throw new RuntimeException(
                    "Transaction error: " + transaction.getError().getMessage()
            );
        }

        String transactionHash = transaction.getTransactionHash();

        if (transactionHash == null || transactionHash.isBlank()) {
            throw new RuntimeException("Transaction hash is null. Transaction was not sent.");
        }

        System.out.println("Transaction hash: " + transactionHash);

        PollingTransactionReceiptProcessor receiptProcessor =
                new PollingTransactionReceiptProcessor(web3j, 15000, 40);

        TransactionReceipt receipt =
                receiptProcessor.waitForTransactionReceipt(transactionHash);

        System.out.println("Transaction receipt status: " + receipt.getStatus());

        if (!"0x1".equals(receipt.getStatus())) {
            throw new RuntimeException("Transaction failed on blockchain: " + transactionHash);
        }

        return transactionHash;
    }

    private BigInteger toRawAmount(String tokenAddress, BigDecimal amount) throws Exception {
        BigInteger tokenDecimals = decimals(tokenAddress);

        return amount
                .multiply(BigDecimal.TEN.pow(tokenDecimals.intValue()))
                .toBigInteger();
    }

    private BigDecimal fromRawAmount(BigInteger rawAmount, BigInteger tokenDecimals) {
        return new BigDecimal(rawAmount)
                .divide(BigDecimal.TEN.pow(tokenDecimals.intValue()));
    }

    public String mint(
            String tokenAddress,
            String senderAddress,
            String toAddress,
            BigDecimal amount
    ) throws Exception {

        Function function = new Function(
                "mint",
                List.of(
                        new Address(toAddress),
                        new Uint256(amount.toBigIntegerExact())
                ),
                List.of()
        );

        return sendTransaction(tokenAddress, function, senderAddress);
    }


    public String burn(
            String tokenAddress,
            String senderAddress,
            BigDecimal amount
    ) throws Exception {

        Function function = new Function(
                "burn",
                List.of(
                        new Uint256(amount.toBigIntegerExact())
                ),
                List.of()
        );

        return sendTransaction(tokenAddress, function, senderAddress);
    }



}