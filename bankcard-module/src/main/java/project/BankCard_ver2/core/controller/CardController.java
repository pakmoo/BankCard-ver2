package project.BankCard_ver2.core.controller;

import org.springframework.web.bind.annotation.*;
import project.BankCard_ver2.core.dto.CardDTO;
import project.BankCard_ver2.core.dto.CardRequest;
import project.BankCard_ver2.core.service.CardService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/card")
public class CardController {
    private CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    @PostMapping("/save")
    public CardDTO saveCard(@RequestBody CardRequest card){
        return cardService.saveCard(card);
    }

    @GetMapping("/{id}")
    public CardDTO findById(@RequestParam Long card_id){
        return cardService.findById(card_id);
    }

    @DeleteMapping("/delete")
    public void deleteCard(@RequestParam Long card_id){
        cardService.deleteCard(card_id);
    }

    @GetMapping("/findAll")
    public List<CardDTO> findAll(){
        return cardService.findAll();
    }

    @GetMapping("/user/{userId}")
    public List<CardDTO> findAllUserCard(@RequestParam Long user_id){
        return cardService.findAllUserCard(user_id);
    }

    @PostMapping("/deposit")
    public CardDTO depositToCard(@RequestParam Long card_id, @RequestParam BigDecimal amount){
        return cardService.depositToCard(card_id, amount);
    }

    @PostMapping("/withdraw")
    public CardDTO withdrawFromCard(@RequestParam Long card_id, @RequestParam BigDecimal amount){
        return cardService.withdrawFromCard(card_id, amount);
    }
}
