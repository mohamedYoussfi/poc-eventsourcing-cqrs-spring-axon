package net.youssfi.ebankqueryservice.service;

import net.youssfi.ebankqueryservice.dtos.AccountStatement;
import net.youssfi.ebankqueryservice.entities.AccountTransaction;
import net.youssfi.ebankqueryservice.queries.GetAccountStatementQuery;
import net.youssfi.ebankqueryservice.repository.AccountRepository;
import net.youssfi.ebankqueryservice.entities.BankAccount;
import net.youssfi.ebankqueryservice.queries.GetAccountByIdQuery;
import net.youssfi.ebankqueryservice.queries.GetAllAccountsQuery;
import net.youssfi.ebankqueryservice.repository.TransactionRepository;
import org.axonframework.queryhandling.QueryHandler;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountQueryHandler {
    private AccountRepository accountRepository;
    private TransactionRepository transactionRepository;

    public AccountQueryHandler(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }


    @QueryHandler
    public List<BankAccount> on (GetAllAccountsQuery query){
        return accountRepository.findAll();
    }
    @QueryHandler
    public BankAccount on (GetAccountByIdQuery query){
        return accountRepository.findById(query.getId())
                .orElseThrow(()->new RuntimeException("Account not found"));
    }
    @QueryHandler
    public AccountStatement on (GetAccountStatementQuery query){
        BankAccount bankAccount = accountRepository.findById(query.getId())
                .orElseThrow(() -> new RuntimeException("Account not found"));
        List<AccountTransaction> transactions = transactionRepository.findByBankAccountId(query.getId());
        return  new AccountStatement(bankAccount, transactions);
    }
}
