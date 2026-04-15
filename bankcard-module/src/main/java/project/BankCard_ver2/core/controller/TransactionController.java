package project.BankCard_ver2.core.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import project.BankCard_ver2.core.dto.TransactionDTO;
import project.BankCard_ver2.core.dto.TransactionRequest;
import project.BankCard_ver2.core.service.TransactionService;

@RestController
@RequestMapping("/api/transaction")
public class TransactionController {
    TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }
    @PostMapping("/transfer")
    public TransactionDTO transactionToCard(@RequestBody TransactionRequest transactionRequest){
        return this.transactionService.transactionToCard(transactionRequest);
    }
}