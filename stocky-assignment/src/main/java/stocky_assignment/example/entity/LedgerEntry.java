package stocky_assignment.example.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.UUID;

@Entity
@Data
public class LedgerEntry {
    @Id
    @GeneratedValue
    private UUID id;

    private String entryType;  // stock_units, cash_outflow, fee
    private double amount;
    private String symbol;
    private double shares;
}

