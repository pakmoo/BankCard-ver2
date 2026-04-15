package project.BankCard_ver2.core.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.BankCard_ver2.core.entity.Card;

import java.util.List;

public interface CardRepository extends JpaRepository<Card, Long> {
    List<Card> findAllByOwnerId(Long ownerid);
}