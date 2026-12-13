package net.youssfi.ebankqueryservice.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;
import net.youssfi.ebank.enums.TransactionType;

import java.time.Instant;

@Entity
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class AccountTransaction {
    @Id
    private String id;
    private double amount;
    private Instant timestamp;
    @Enumerated(EnumType.STRING)
    private TransactionType type;
    private String currency;
    @ManyToOne
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private BankAccount bankAccount;
}
