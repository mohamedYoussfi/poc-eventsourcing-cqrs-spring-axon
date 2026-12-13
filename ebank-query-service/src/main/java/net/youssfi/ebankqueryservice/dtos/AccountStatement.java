package net.youssfi.ebankqueryservice.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import net.youssfi.ebankqueryservice.entities.AccountTransaction;
import net.youssfi.ebankqueryservice.entities.BankAccount;

import java.util.List;
@Getter @Setter @AllArgsConstructor
public class AccountStatement {
    private BankAccount bankAccount;
    private List<AccountTransaction> transactions;
}
