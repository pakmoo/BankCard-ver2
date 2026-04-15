package project.BankCard_ver2.core.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TransactionDTO (String transactionName,
                              LocalDateTime timeTransfer,
                              BigDecimal amount, String descriptionTransaction){
}