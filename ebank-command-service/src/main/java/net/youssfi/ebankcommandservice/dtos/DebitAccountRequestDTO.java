package net.youssfi.ebankcommandservice.dtos;

import net.youssfi.ebank.enums.AccountStatus;

public record DebitAccountRequestDTO(
        String accountId,
        double amount, String currency
) {
}
