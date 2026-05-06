package com.kunal.smartsearch.entity;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity public class SearchAnalytics{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; private String queryText; private int resultCount; private boolean cacheHit; private long latencyMs; private LocalDateTime createdAt;
 public SearchAnalytics(){} public SearchAnalytics(String q,int r,boolean c,long l){queryText=q;resultCount=r;cacheHit=c;latencyMs=l;createdAt=LocalDateTime.now();}
 public Long getId(){return id;} public String getQueryText(){return queryText;} public int getResultCount(){return resultCount;} public boolean isCacheHit(){return cacheHit;} public long getLatencyMs(){return latencyMs;} public LocalDateTime getCreatedAt(){return createdAt;}
}
