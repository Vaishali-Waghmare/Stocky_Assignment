package stocky_assignment.example.service;


import stocky_assignment.example.entity.PriceCache;
import stocky_assignment.example.repository.PriceCacheRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class PriceUpdateService {
    private final PriceCacheRepository repo;
    private final Random rand = new Random();

    // Run every hour
    @Scheduled(fixedRate = 60 * 60 * 1000)
    public void updatePrices() {
        String[] symbols = {"RELIANCE", "TCS", "INFY"};
        for (String s : symbols) {
            double price = 500 + rand.nextDouble() * 3000;
            PriceCache pc = new PriceCache();
            pc.setSymbol(s);
            pc.setPriceInr(price);
            pc.setFetchedAt(LocalDateTime.now());
            repo.save(pc);
        }
        System.out.println("Updated prices at " + LocalDateTime.now());
    }
}

