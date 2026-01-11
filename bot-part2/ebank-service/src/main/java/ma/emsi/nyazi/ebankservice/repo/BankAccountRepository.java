package ma.emsi.nyazi.ebankservice.repo;

import ma.emsi.nyazi.ebankservice.entities.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankAccountRepository extends JpaRepository<BankAccount, String> {
}