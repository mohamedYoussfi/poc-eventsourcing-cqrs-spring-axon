package net.youssfi.ebankqueryservice.controllers;

import net.youssfi.ebankqueryservice.dtos.AccountStatement;
import net.youssfi.ebankqueryservice.entities.BankAccount;
import net.youssfi.ebankqueryservice.queries.GetAccountByIdQuery;
import net.youssfi.ebankqueryservice.queries.GetAccountStatementQuery;
import net.youssfi.ebankqueryservice.queries.GetAllAccountsQuery;
import org.axonframework.messaging.responsetypes.ResponseTypes;
import org.axonframework.queryhandling.QueryGateway;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/query")
public class AccountQueryRestController {
    private QueryGateway queryGateway;

    public AccountQueryRestController(QueryGateway queryGateway) {
        this.queryGateway = queryGateway;
    }


    @GetMapping("/accounts")
    public CompletableFuture<List<BankAccount>> accountList(){
        CompletableFuture<List<BankAccount>> response = queryGateway.query(new GetAllAccountsQuery(),
                ResponseTypes.multipleInstancesOf(BankAccount.class));
        return response;
    }
    @GetMapping("/accounts/{id}")
    public CompletableFuture<BankAccount> accountById(@PathVariable String id){
        CompletableFuture<BankAccount> response = queryGateway.query(new GetAccountByIdQuery(id),
                ResponseTypes.instanceOf(BankAccount.class));
        return response;
    }
    @GetMapping("/accounts/{id}/transactions")
    public CompletableFuture<AccountStatement> accountStatement(@PathVariable String id){
        CompletableFuture<AccountStatement> response = queryGateway.query(new GetAccountStatementQuery(id),
                ResponseTypes.instanceOf(AccountStatement.class));
        return response;
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Map<String, Object> exceptionHandler(Exception e){
        return Map.of("errorMessage", e.getMessage());
    }
}
