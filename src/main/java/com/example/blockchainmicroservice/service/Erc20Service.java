/**
 * Service for interacting with ERC20 token smart contracts.
 *
 * This service uses Web3j to communicate with a deployed ERC20 contract
 * on Sepolia through the Alchemy RPC connection.
 *
 * It supports read operations:
 * - token name
 * - token symbol
 * - wallet token balance
 *
 * It also supports a write operation:
 * - transfer tokens from the backend wallet to another wallet
 *
 * Read operations use ethCall and do not require gas or a private key.
 * The transfer operation creates a real blockchain transaction, so it
 * requires the wallet private key and Sepolia ETH to pay gas.
 */
package com.example.blockchainmicroservice.service;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.web3j.abi.FunctionEncoder;
import org.web3j.abi.FunctionReturnDecoder;
import org.web3j.abi.TypeReference;
import org.web3j.abi.datatypes.Address;
import org.web3j.abi.datatypes.Bool;
import org.web3j.abi.datatypes.Function;
import org.web3j.abi.datatypes.Utf8String;
import org.web3j.abi.datatypes.generated.Uint256;
import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.DefaultBlockParameterName;
import org.web3j.protocol.core.methods.request.Transaction;
import org.web3j.protocol.core.methods.response.EthSendTransaction;
import org.web3j.tx.RawTransactionManager;
import org.web3j.utils.Convert;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

@Service
public class Erc20Service {

    private final Web3j web3j;

    @Value("${wallet.private-key}")
    private String privateKey;

    public Erc20Service(Web3j web3j) {
        this.web3j = web3j;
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

    public BigDecimal balanceOf(String tokenAddress, String walletAddress) throws Exception {
        Function function = new Function(
                "balanceOf",
                List.of(new Address(walletAddress)),
                List.of(new TypeReference<Uint256>() {})
        );

        String encodedFunction = FunctionEncoder.encode(function);

        var response = web3j.ethCall(
                Transaction.createEthCallTransaction(null, tokenAddress, encodedFunction),
                DefaultBlockParameterName.LATEST
        ).send();

        var decoded = FunctionReturnDecoder.decode(
                response.getValue(),
                function.getOutputParameters()
        );

        BigInteger rawBalance = (BigInteger) decoded.get(0).getValue();

        return Convert.fromWei(rawBalance.toString(), Convert.Unit.ETHER);
    }

    public String transfer(String tokenAddress, String toAddress, BigDecimal amount) throws Exception {
        BigInteger amountInSmallestUnit = Convert.toWei(
                amount.toString(),
                Convert.Unit.ETHER
        ).toBigInteger();

        Function function = new Function(
                "transfer",
                List.of(
                        new Address(toAddress),
                        new Uint256(amountInSmallestUnit)
                ),
                List.of(new TypeReference<Bool>() {})
        );

        String encodedFunction = FunctionEncoder.encode(function);

        Credentials credentials = Credentials.create(privateKey);

        long sepoliaChainId = 11155111L;

        RawTransactionManager transactionManager =
                new RawTransactionManager(web3j, credentials, sepoliaChainId);

        BigInteger gasPrice = web3j.ethGasPrice().send().getGasPrice();
        BigInteger gasLimit = BigInteger.valueOf(100000);

        EthSendTransaction transaction = transactionManager.sendTransaction(
                gasPrice,
                gasLimit,
                tokenAddress,
                encodedFunction,
                BigInteger.ZERO
        );

        if (transaction.hasError()) {
            throw new RuntimeException(transaction.getError().getMessage());
        }

        return transaction.getTransactionHash();
    }

    private String callStringFunction(String contractAddress, Function function) throws Exception {
        String encodedFunction = FunctionEncoder.encode(function);

        var response = web3j.ethCall(
                Transaction.createEthCallTransaction(null, contractAddress, encodedFunction),
                DefaultBlockParameterName.LATEST
        ).send();

        var decoded = FunctionReturnDecoder.decode(
                response.getValue(),
                function.getOutputParameters()
        );

        return decoded.get(0).getValue().toString();
    }
}