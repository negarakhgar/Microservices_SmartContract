/**
 * Configuration class for creating the Web3j client.
 *
 * This class reads the blockchain RPC URL from application.properties
 * and creates one Web3j bean connected to the Ethereum Sepolia network
 * through Alchemy.
 *
 * Other services, such as BlockchainService and Erc20Service, use this
 * Web3j bean to read blockchain data and send transactions.
 */
package com.example.blockchainmicroservice.config;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.http.HttpService;

@Configuration
public class Web3jConfig {

    @Value("${blockchain.rpc-url}")
    private String rpcUrl;

    @Bean
    public Web3j web3j() {
        return Web3j.build(new HttpService(rpcUrl));
    }
}