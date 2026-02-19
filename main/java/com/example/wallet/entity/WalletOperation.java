package com.example.wallet.entity;

import com.example.wallet.model.OperationType;
import jakarta.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "wallet_operation", uniqueConstraints = @UniqueConstraint(columnNames = "request_id"))
public class WalletOperation {

    @Id
    private UUID id;

    @Column(name = "wallet_id")
    private UUID walletId;

    @Column(name = "request_id", nullable = false)
    private UUID requestId;

    private long amount;

    @Enumerated(EnumType.STRING)
    private OperationType operationType;

    public WalletOperation() {}

    public WalletOperation(UUID id, UUID walletId, UUID requestId,
                           long amount, OperationType operationType) {
        this.id = id;
        this.walletId = walletId;
        this.requestId = requestId;
        this.amount = amount;
        this.operationType = operationType;
    }
}
