package net.youssfi.ebank.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import net.youssfi.ebank.enums.AccountStatus;
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountStatusChangedEvent {
    private String accountId;
    private AccountStatus status;
}
