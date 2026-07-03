/**
 * REST controller for general blockchain information.
 *
 * This controller exposes endpoints for reading data from the Sepolia
 * blockchain through BlockchainService. It supports reading the latest
 * block number and the ETH balance of a wallet address.
 *
 * This controller is not responsible for ERC20 token operations.
 * Token-specific endpoints are handled by Erc20Controller.
 */
package com.example.blockchainmicroservice.controller;
import com.example.blockchainmicroservice.service.BlockchainService;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

@RestController
@RequestMapping("/api/blockchain")
public class BlockchainController {

    private final BlockchainService blockchainService;

    public BlockchainController(BlockchainService blockchainService) {
        this.blockchainService = blockchainService;
    }

    @GetMapping("/block-number")
    public String getBlockNumber() throws Exception {
        return blockchainService.getBlockNumber();
    }

    @GetMapping("/balance/{walletAddress}")
    public BigDecimal getBalance(@PathVariable String walletAddress) throws Exception {
        return blockchainService.getEthBalance(walletAddress);
    }
}