package com.kunal.smartsearch.repository;
import com.kunal.smartsearch.entity.SearchAnalytics; import org.springframework.data.jpa.repository.*;
public interface SearchAnalyticsRepository extends JpaRepository<SearchAnalytics,Long>{
 long countByCacheHitTrue(); @Query("SELECT AVG(a.latencyMs) FROM SearchAnalytics a") Double averageLatency();
}
