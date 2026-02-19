package com.example.wallet.service;

import com.example.wallet.entity.*;
import com.example.wallet.model.OperationType;
import com.example.wallet.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;

@Service
public class WalletService {

    private final WalletRepository walletRepo;
    private final WalletOperationRepository operationRepo;

    public WalletService(WalletRepository walletRepo, WalletOperationRepository operationRepo) {
        this.walletRepo = walletRepo;
        this.operationRepo = operationRepo;
    }

    @Transactional
    public long process(UUID walletId, UUID requestId, OperationType type, long amount) {

        if (operationRepo.existsByRequestId(requestId)) {
            return walletRepo.findById(walletId).orElseThrow().getBalance();
        }

        Wallet wallet = walletRepo.findByIdForUpdate(walletId).orElseThrow();

        if (type == OperationType.WITHDRAW && wallet.getBalance() < amount) {
            throw new RuntimeException("Insufficient funds");
        }

        wallet.setBalance(
            type == OperationType.DEPOSIT
                ? wallet.getBalance() + amount
                : wallet.getBalance() - amount
        );

        operationRepo.save(new WalletOperation(
            UUID.randomUUID(), walletId, requestId, amount, type
        ));

        return wallet.getBalance();
    }
}
