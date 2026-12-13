package net.youssfi.ebankqueryservice.repository;

import net.youssfi.ebankqueryservice.entities.AccountTransaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransactionRepository extends JpaRepository<AccountTransaction, String> {
    List<AccountTransaction> findByBankAccountId(String accountId);
}
