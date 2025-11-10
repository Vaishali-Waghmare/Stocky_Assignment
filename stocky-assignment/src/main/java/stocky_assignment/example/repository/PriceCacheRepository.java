package stocky_assignment.example.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import stocky_assignment.example.entity.PriceCache;

public interface PriceCacheRepository extends JpaRepository<PriceCache, String> {}

