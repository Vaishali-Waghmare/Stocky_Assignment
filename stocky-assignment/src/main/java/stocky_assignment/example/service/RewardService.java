package stocky_assignment.example.service;

import stocky_assignment.example.entity.*;
import stocky_assignment.example.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import stocky_assignment.example.entity.Holding;
import stocky_assignment.example.entity.LedgerEntry;
import stocky_assignment.example.entity.PriceCache;
import stocky_assignment.example.entity.RewardEvent;
import stocky_assignment.example.repository.HoldingRepository;
import stocky_assignment.example.repository.LedgerRepository;
import stocky_assignment.example.repository.PriceCacheRepository;
import stocky_assignment.example.repository.RewardRepository;

import java.time.LocalDateTime;
import java.util.*;

@Service
@RequiredArgsConstructor
public class RewardService {

    private final RewardRepository rewardRepo;
    private final HoldingRepository holdingRepo;
    private final LedgerRepository ledgerRepo;
    private final PriceCacheRepository priceRepo;

    @Transactional
    public RewardEvent addReward(UUID userId, String symbol, double shares) {
        RewardEvent reward = new RewardEvent();
        reward.setUserId(userId);
        reward.setSymbol(symbol);
        reward.setShares(shares);
        reward.setTimestamp(LocalDateTime.now());
        rewardRepo.save(reward);

        // update holdings
        Holding holding = holdingRepo.findByUserIdAndSymbol(userId, symbol)
                .orElseGet(() -> {
                    Holding h = new Holding();
                    h.setUserId(userId);
                    h.setSymbol(symbol);
                    h.setShares(0);
                    return h;
                });
        holding.setShares(holding.getShares() + shares);
        holdingRepo.save(holding);

        // ledger entries
        LedgerEntry stockEntry = new LedgerEntry();
        stockEntry.setEntryType("stock_units");
        stockEntry.setSymbol(symbol);
        stockEntry.setShares(shares);
        ledgerRepo.save(stockEntry);

        double price = priceRepo.findById(symbol)
                .map(PriceCache::getPriceInr)
                .orElse(1000.0);
        double cashOutflow = price * shares;
        double fee = cashOutflow * 0.01;

        LedgerEntry cashEntry = new LedgerEntry();
        cashEntry.setEntryType("cash_outflow");
        cashEntry.setAmount(cashOutflow);
        ledgerRepo.save(cashEntry);

        LedgerEntry feeEntry = new LedgerEntry();
        feeEntry.setEntryType("fee");
        feeEntry.setAmount(fee);
        ledgerRepo.save(feeEntry);

        return reward;
    }

    public List<RewardEvent> getTodayRewards(UUID userId) {
        LocalDateTime start = LocalDateTime.now().withHour(0).withMinute(0).withSecond(0);
        LocalDateTime end = start.plusDays(1);
        return rewardRepo.findByUserIdAndTimestampBetween(userId, start, end);
    }

    public List<Holding> getHoldings(UUID userId) {
        return holdingRepo.findAll().stream().filter(h -> h.getUserId().equals(userId)).toList();
    }
}

