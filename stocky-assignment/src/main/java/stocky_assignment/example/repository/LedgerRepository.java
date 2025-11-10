package stocky_assignment.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import stocky_assignment.example.entity.LedgerEntry;

import java.util.UUID;

public interface LedgerRepository extends JpaRepository<LedgerEntry, UUID> {}
