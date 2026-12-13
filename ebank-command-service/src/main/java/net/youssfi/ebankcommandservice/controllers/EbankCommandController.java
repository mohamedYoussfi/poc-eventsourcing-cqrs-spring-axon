package net.youssfi.ebankcommandservice.controllers;

import net.youssfi.ebankcommandservice.commands.AddAccountCommand;
import net.youssfi.ebankcommandservice.commands.ChangeAccountStatusCommand;
import net.youssfi.ebankcommandservice.commands.CreditAccountCommand;
import net.youssfi.ebankcommandservice.commands.DebitAccountCommand;
import net.youssfi.ebankcommandservice.dtos.AddAccountRequestDTO;
import net.youssfi.ebankcommandservice.dtos.ChangeAccountStatusRequestDTO;
import net.youssfi.ebankcommandservice.dtos.CreditAccountRequestDTO;
import net.youssfi.ebankcommandservice.dtos.DebitAccountRequestDTO;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/commands")
public class EbankCommandController {
    private CommandGateway commandGateway;

    public EbankCommandController(CommandGateway commandGateway) {
        this.commandGateway = commandGateway;
    }

    @PostMapping("/accounts/add")
    public CompletableFuture<String> addNewAccount(@RequestBody AddAccountRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new AddAccountCommand(
                UUID.randomUUID().toString(),
                request.initialBalance(),
                request.currency()
        ));
        return response;
    }
    @PostMapping("/accounts/changeStatus")
    public CompletableFuture<String> addNewAccount(@RequestBody ChangeAccountStatusRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new ChangeAccountStatusCommand(
                request.accountId(),
                request.status()
        ));
        return response;
    }
    @PostMapping("/accounts/debit")
    public CompletableFuture<String> debitAccount(@RequestBody DebitAccountRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new DebitAccountCommand(
                request.accountId(),
                request.amount(),
                request.currency()
        ));
        return response;
    }
    @PostMapping("/accounts/credit")
    public CompletableFuture<String> creditAccount(@RequestBody CreditAccountRequestDTO request){
        CompletableFuture<String> response = commandGateway.send(new CreditAccountCommand(
                request.accountId(),
                request.amount(),
                request.currency()
        ));
        return response;
    }
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public String exceptionHandler(Exception exception){
        return exception.getMessage();
    }
}
