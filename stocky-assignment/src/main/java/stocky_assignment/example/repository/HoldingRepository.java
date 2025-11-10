package stocky_assignment.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import stocky_assignment.example.entity.Holding;

import java.util.Optional;
import java.util.UUID;

public interface HoldingRepository extends JpaRepository<Holding, UUID> {
    Optional<Holding> findByUserIdAndSymbol(UUID userId, String symbol);
}

