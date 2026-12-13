package net.youssfi.ebankcommandservice.dtos;

import net.youssfi.ebank.enums.AccountStatus;

public record ChangeAccountStatusRequestDTO(
        String accountId,
        AccountStatus status
) {
}
