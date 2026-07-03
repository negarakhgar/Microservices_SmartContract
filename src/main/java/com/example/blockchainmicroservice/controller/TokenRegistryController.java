/**
 * REST controller for storing and reading deployed token contract metadata.
 *
 * This controller manages token records in the local database through
 * TokenRegistryService. It does not call the blockchain directly.
 *
 * Supported operations:
 * - save a token contract record
 * - get all saved token records
 * - find a token record by contract address
 */
package com.example.blockchainmicroservice.controller;
import com.example.blockchainmicroservice.model.TokenEntity;
import com.example.blockchainmicroservice.service.TokenRegistryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/token-registry")
public class TokenRegistryController {

    private final TokenRegistryService tokenRegistryService;

    public TokenRegistryController(TokenRegistryService tokenRegistryService) {
        this.tokenRegistryService = tokenRegistryService;
    }

    @PostMapping
    public TokenEntity saveToken(@RequestBody TokenEntity tokenEntity) {
        return tokenRegistryService.saveToken(tokenEntity);
    }

    @GetMapping
    public List<TokenEntity> getAllTokens() {
        return tokenRegistryService.getAllTokens();
    }

    @GetMapping("/{contractAddress}")
    public TokenEntity getTokenByAddress(@PathVariable String contractAddress) {
        return tokenRegistryService.getTokenByAddress(contractAddress);
    }
}