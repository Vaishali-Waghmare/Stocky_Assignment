package stocky_assignment.example.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class PriceCache {
    @Id
    private String symbol;
    private double priceInr;
    private LocalDateTime fetchedAt;
}

