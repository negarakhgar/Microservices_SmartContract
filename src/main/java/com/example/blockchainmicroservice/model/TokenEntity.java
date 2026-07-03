/**
 * JPA entity representing a deployed ERC20 token contract saved in the database.
 *
 * Each TokenEntity is stored as one row in the "tokens" table. It keeps
 * basic metadata about a token contract, such as its name, symbol, and
 * deployed contract address.
 *
 * The contractAddress field is required and must be unique, because one
 * deployed smart contract address should only be saved once.
 *
 * This entity does not store token balances. Token balances remain on the
 * blockchain and are read through Erc20Service.
 */
package com.example.blockchainmicroservice.model;
import jakarta.persistence.*;

@Entity
@Table(name = "tokens")
public class TokenEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String symbol;

    @Column(unique = true, nullable = false)
    private String contractAddress;

    public TokenEntity() {
    }

    public TokenEntity(String name, String symbol, String contractAddress) {
        this.name = name;
        this.symbol = symbol;
        this.contractAddress = contractAddress;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getContractAddress() {
        return contractAddress;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }

    public void setContractAddress(String contractAddress) {
        this.contractAddress = contractAddress;
    }
}