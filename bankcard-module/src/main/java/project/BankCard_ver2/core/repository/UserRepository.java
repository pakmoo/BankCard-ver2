package project.BankCard_ver2.core.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.BankCard_ver2.core.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
