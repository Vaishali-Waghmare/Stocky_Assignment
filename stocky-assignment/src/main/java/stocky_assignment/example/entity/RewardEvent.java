package stocky_assignment.example.entity;


import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Data
public class RewardEvent {
    @Id
    @GeneratedValue
    private UUID id;

    private UUID userId;
    private String symbol;
    private double shares;
    private LocalDateTime timestamp;
    private String externalId;
}
