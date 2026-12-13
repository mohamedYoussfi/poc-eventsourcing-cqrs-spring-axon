package net.youssfi.ebankqueryservice.service;

import lombok.extern.slf4j.Slf4j;
import net.youssfi.ebank.enums.TransactionType;
import net.youssfi.ebank.events.AccountCreatedEvent;
import net.youssfi.ebank.events.AccountCreditedEvent;
import net.youssfi.ebank.events.AccountDebitedEvent;
import net.youssfi.ebank.events.AccountStatusChangedEvent;
import net.youssfi.ebankqueryservice.entities.AccountTransaction;
import net.youssfi.ebankqueryservice.repository.AccountRepository;
import net.youssfi.ebankqueryservice.entities.BankAccount;
import net.youssfi.ebankqueryservice.repository.TransactionRepository;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class AccountServiceEventHandler {
    private AccountRepository accountRepository;
    private TransactionRepository transactionRepository;

    public AccountServiceEventHandler(AccountRepository accountRepository, TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @EventHandler
    public void on (AccountCreatedEvent event, EventMessage eventMessage){
        log.info("============  Query Side ============");
        log.info("====== AccountCreatedEvent received ==========");
        BankAccount bankAccount = BankAccount.builder()
                .id(event.getAccountId())
                .balance(event.getInitialBalance())
                .currency(event.getCurrency())
                .status(event.getStatus())
                .createdAt(eventMessage.getTimestamp())
                .build();
        accountRepository.save(bankAccount);
        log.info("==============================================");
    }

    @EventHandler
    public void on (AccountStatusChangedEvent event){
        log.info("*********  Query Side ***********");
        BankAccount bankAccount = accountRepository.findById(event.getAccountId())
                        .orElseThrow(()->new RuntimeException("Account Not found"));
        bankAccount.setStatus(event.getStatus());
        accountRepository.save(bankAccount);
        log.info("***************************************");
    }
    @EventHandler
    public void on (AccountDebitedEvent event, EventMessage eventMessage){
        log.info("*********  Query Side ***********");
        log.info("AccountDebitedEvent received");
        BankAccount bankAccount = accountRepository.findById(event.getAccountId())
                .orElseThrow(()->new RuntimeException("Account Not found"));
        bankAccount.setBalance(bankAccount.getBalance()-event.getAmount());
        BankAccount savedAccount = accountRepository.save(bankAccount);
        AccountTransaction accountTransaction= AccountTransaction.builder()
                .id(eventMessage.getIdentifier())
                .amount(event.getAmount())
                .timestamp(eventMessage.getTimestamp())
                .type(TransactionType.DEBIT)
                .currency(event.getCurrency())
                .bankAccount(savedAccount)
                .build();
        transactionRepository.save(accountTransaction);

        log.info("***************************************");
    }
    @EventHandler
    public void on (AccountCreditedEvent event, EventMessage eventMessage){
        log.info("*********  Query Side ***********");
        log.info("AccountCreditedEvent received");
        BankAccount bankAccount = accountRepository.findById(event.getAccountId())
                .orElseThrow(()->new RuntimeException("Account Not found"));
        bankAccount.setBalance(bankAccount.getBalance()+event.getAmount());
        BankAccount savedAccount = accountRepository.save(bankAccount);
        AccountTransaction accountTransaction= AccountTransaction.builder()
                .id(eventMessage.getIdentifier())
                .amount(event.getAmount())
                .timestamp(eventMessage.getTimestamp())
                .type(TransactionType.CREDIT)
                .currency(event.getCurrency())
                .bankAccount(savedAccount)
                .build();
        transactionRepository.save(accountTransaction);

        log.info("***************************************");
    }
}
