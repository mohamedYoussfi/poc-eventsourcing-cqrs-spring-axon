package net.youssfi.ebankcommandservice.aggregates;

import lombok.extern.slf4j.Slf4j;
import net.youssfi.ebank.enums.AccountStatus;
import net.youssfi.ebank.events.AccountCreatedEvent;
import net.youssfi.ebank.events.AccountCreditedEvent;
import net.youssfi.ebank.events.AccountDebitedEvent;
import net.youssfi.ebank.events.AccountStatusChangedEvent;
import net.youssfi.ebankcommandservice.commands.AddAccountCommand;
import net.youssfi.ebankcommandservice.commands.ChangeAccountStatusCommand;
import net.youssfi.ebankcommandservice.commands.CreditAccountCommand;
import net.youssfi.ebankcommandservice.commands.DebitAccountCommand;
import net.youssfi.ebankcommandservice.dtos.ChangeAccountStatusRequestDTO;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

@Aggregate
@Slf4j
public class AccountAggregate {
    @AggregateIdentifier
    private String accountId;
    private double balance;
    private String currency;
    private AccountStatus status;
    // Pour Axon
    public AccountAggregate(){}
    @CommandHandler
    public AccountAggregate(AddAccountCommand command){
        log.info("##### AddAccountCommand received #######");
        if(command.getInitialBalance()<=0) throw
                new IllegalArgumentException("The initial balance should be positive");
        AggregateLifecycle.apply(
                new AccountCreatedEvent(
                    command.getAccountId(),
                    command.getInitialBalance(),
                    command.getCurrency(),
                    AccountStatus.CREATED
                )
        );
    }
    @CommandHandler
    public void handle(ChangeAccountStatusCommand command){
        log.info("##### ChangeAccountStatusCommand received #######");
        if(command.getStatus().equals(this.status)) throw new RuntimeException(
                "Account is already in this status"
        );
        AggregateLifecycle.apply(
                new AccountStatusChangedEvent(
                        command.getAccountId(),
                        command.getStatus()
                )
        );
    }

    @CommandHandler
    public void handle(DebitAccountCommand command){
        log.info("##### DebitAccountCommand received #######");
        if(command.getAmount()<=0) throw new IllegalArgumentException("Amount must be positive");
        if(!this.status.equals(AccountStatus.ACTIVATED))
            throw new RuntimeException("Account Not Activated");
        if(this.balance <= command.getAmount())
            throw new RuntimeException("Balance not sufficient ");
        AggregateLifecycle.apply(
                new AccountDebitedEvent(
                       command.getAccountId(),
                        command.getAmount(), command.getCurrency()
                )
        );
    }
    @CommandHandler
    public void handle(CreditAccountCommand command){
        log.info("##### CreditAccountCommand received #######");
        if(command.getAmount()<=0) throw new IllegalArgumentException("Amount must be positive");
        if(!this.status.equals(AccountStatus.ACTIVATED))
            throw new RuntimeException("Account Not Activated");
        AggregateLifecycle.apply(
                new AccountCreditedEvent(
                        command.getAccountId(),
                        command.getAmount(), command.getCurrency()
                )
        );
    }
    @EventSourcingHandler
    public void on(AccountCreatedEvent event){
        log.info("##### AccountCreatedEvent occured #######");
        this.accountId = event.getAccountId();
        this.balance = event.getInitialBalance();
        this.status = event.getStatus();
        this.currency = event.getCurrency();
    }
    @EventSourcingHandler
    public void on(AccountStatusChangedEvent event){
        log.info("##### AccountStatusChangedEvent occured #######");
        this.status = event.getStatus();
    }
    @EventSourcingHandler
    public void on(AccountDebitedEvent event){
        log.info("##### AccountDebitedEvent occured #######");
        this.balance = this.balance - event.getAmount();
    }
    @EventSourcingHandler
    public void on(AccountCreditedEvent event){
        log.info("##### AccountCreditedEvent occured #######");
        this.balance = this.balance + event.getAmount();
    }
}
