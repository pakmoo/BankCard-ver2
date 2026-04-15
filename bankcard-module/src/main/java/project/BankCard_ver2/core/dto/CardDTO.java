package project.BankCard_ver2.core.dto;

import project.BankCard_ver2.core.entity.enums.CardStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record CardDTO(String cardNum, CardStatus cardStatus, BigDecimal balance, LocalDate expirationDate, List<TransactionDTO> transactions) {

}
