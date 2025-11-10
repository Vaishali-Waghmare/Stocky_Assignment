package stocky_assignment.example.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;

@Entity
@Data
public class Holding {
    @Id
    @GeneratedValue
    private UUID id;

    private UUID userId;
    private String symbol;
    private double shares;
}
