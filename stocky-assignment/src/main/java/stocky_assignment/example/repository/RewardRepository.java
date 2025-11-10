package stocky_assignment.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import stocky_assignment.example.entity.RewardEvent;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface RewardRepository extends JpaRepository<RewardEvent, UUID> {
    List<RewardEvent> findByUserIdAndTimestampBetween(UUID userId, LocalDateTime start, LocalDateTime end);
}
