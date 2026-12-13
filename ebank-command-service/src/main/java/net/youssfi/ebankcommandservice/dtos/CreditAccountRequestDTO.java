package net.youssfi.ebankcommandservice.dtos;

public record CreditAccountRequestDTO(
        String accountId,
        double amount, String currency
) {
}
