package stocky_assignment.example.controller;

import stocky_assignment.example.entity.*;
import stocky_assignment.example.service.RewardService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import stocky_assignment.example.entity.RewardEvent;

import java.util.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class RewardController {

    private final RewardService rewardService;

    @PostMapping("/reward")
    public RewardEvent addReward(@RequestBody Map<String, Object> body) {
        UUID userId = UUID.fromString(body.get("userId").toString());
        String symbol = body.get("symbol").toString();
        double shares = Double.parseDouble(body.get("shares").toString());
        return rewardService.addReward(userId, symbol, shares);
    }

    @GetMapping("/today-stocks/{userId}")
    public List<RewardEvent> todayStocks(@PathVariable UUID userId) {
        return rewardService.getTodayRewards(userId);
    }

    @GetMapping("/portfolio/{userId}")
    public List<Holding> portfolio(@PathVariable UUID userId) {
        return rewardService.getHoldings(userId);
    }
}
