package com.example.blockchainmicroservice.service;

import com.example.blockchainmicroservice.dto.WalletCreateRequest;
import com.example.blockchainmicroservice.dto.WalletResponse;
import com.example.blockchainmicroservice.exception.DuplicateWalletException;
import com.example.blockchainmicroservice.exception.WalletNotFoundException;
import com.example.blockchainmicroservice.model.WalletEntity;
import com.example.blockchainmicroservice.repository.WalletRepository;
import org.springframework.stereotype.Service;
import org.web3j.crypto.Credentials;

import java.util.List;

@Service
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    public WalletResponse saveWallet(WalletCreateRequest request) {
        Credentials credentials = Credentials.create(request.getPrivateKey());
        String address = credentials.getAddress();

        if (walletRepository.findByAddressIgnoreCase(address).isPresent()) {
            throw new DuplicateWalletException("Wallet already exists in database");
        }

        WalletEntity wallet = new WalletEntity();
        wallet.setLabel(request.getLabel());
        wallet.setAddress(address);
        wallet.setPrivateKey(request.getPrivateKey());

        WalletEntity savedWallet = walletRepository.save(wallet);

        return new WalletResponse(
                savedWallet.getId(),
                savedWallet.getLabel(),
                savedWallet.getAddress()
        );
    }

    public List<WalletResponse> getAllWallets() {
        return walletRepository.findAll()
                .stream()
                .map(wallet -> new WalletResponse(
                        wallet.getId(),
                        wallet.getLabel(),
                        wallet.getAddress()
                ))
                .toList();
    }

    public String getPrivateKeyByAddress(String address) {
        WalletEntity wallet = walletRepository.findByAddressIgnoreCase(address)
                .orElseThrow(() -> new WalletNotFoundException("Wallet not found: " + address));

        return wallet.getPrivateKey();
    }
}