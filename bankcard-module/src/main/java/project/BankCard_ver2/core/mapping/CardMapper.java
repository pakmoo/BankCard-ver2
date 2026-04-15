package project.BankCard_ver2.core.mapping;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;
import project.BankCard_ver2.core.dto.CardDTO;
import project.BankCard_ver2.core.entity.Card;

@Mapper(componentModel = "spring")

public interface CardMapper {
    @Mapping(source = "cardNumber", target = "cardNum")
    @Mapping(source = "listTransaction", target = "transactions")
    CardDTO cardToCardDTO(Card card);
}