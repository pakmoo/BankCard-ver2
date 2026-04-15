package project.BankCard_ver2.core.dto;

import java.util.List;

public record UserDTO (String username, String role, List<CardDTO> cards){
}

