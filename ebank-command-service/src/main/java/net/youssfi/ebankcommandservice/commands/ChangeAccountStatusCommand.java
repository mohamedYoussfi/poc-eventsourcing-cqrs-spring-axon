package net.youssfi.ebankcommandservice.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import net.youssfi.ebank.enums.AccountStatus;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
@Getter @AllArgsConstructor
public class ChangeAccountStatusCommand {
    @TargetAggregateIdentifier
    private String accountId;
    private AccountStatus status;
}
