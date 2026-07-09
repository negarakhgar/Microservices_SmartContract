/**
 * Service for reading general blockchain data from Sepolia.
 *
 * This service uses the Web3j client created in Web3jConfig to communicate
 * with the blockchain through the Alchemy RPC endpoint.
 *
 * It currently supports:
 * - reading the latest block number
 * - reading the ETH balance of a wallet address
 *
 * This service does not interact with ERC20 token contracts directly.
 * Token-specific logic is handled by Erc20Service.
 */
package com.example.blockchainmicroservice.service;
import org.springframework.stereotype.Service;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.DefaultBlockParameterName;
import org.web3j.utils.Convert;

import java.math.BigDecimal;

@Service
public class BlockchainService {

    private final Web3j web3j;

    public BlockchainService(Web3j web3j) {
        this.web3j = web3j;
    }

    public String getBlockNumber() throws Exception {
        return web3j.ethBlockNumber()
                .send()
                .getBlockNumber()
                .toString();
    }

    public BigDecimal getEthBalance(String walletAddress) throws Exception {
        var balanceWei = web3j.ethGetBalance(
                walletAddress,
                DefaultBlockParameterName.LATEST
        ).send().getBalance();

        return Convert.fromWei(balanceWei.toString(), Convert.Unit.ETHER);
    }

}