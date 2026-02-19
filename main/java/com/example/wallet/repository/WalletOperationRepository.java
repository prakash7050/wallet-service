package com.example.wallet.repository;

import com.example.wallet.entity.WalletOperation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface WalletOperationRepository extends JpaRepository<WalletOperation, UUID> {
    boolean existsByRequestId(UUID requestId);
}
