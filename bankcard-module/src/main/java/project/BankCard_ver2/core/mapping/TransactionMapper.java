package project.BankCard_ver2.core.mapping;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.stereotype.Component;
import project.BankCard_ver2.core.dto.TransactionDTO;
import project.BankCard_ver2.core.dto.TransactionRequest;
import project.BankCard_ver2.core.entity.Transaction;

@Mapper(componentModel = "spring")
public interface TransactionMapper {
    //входящие данные
    @Mapping(source = "purpose", target = "name")
    Transaction dtoToTransaction(TransactionRequest transactionRequest);

    //выходящие данные
    @Mapping(source = "name", target = "transactionName")
    @Mapping(source = "time", target = "timeTransfer")
    TransactionDTO transactionToDTO(Transaction transaction);

}