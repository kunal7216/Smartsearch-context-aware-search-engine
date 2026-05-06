package com.kunal.smartsearch.service;
import com.kunal.smartsearch.dto.DashboardResponse; import com.kunal.smartsearch.repository.*; import org.springframework.stereotype.Service;
@Service public class DashboardService{
 private final DocumentRepository docs; private final SearchIndexRepository idx; private final SearchAnalyticsRepository analytics;
 public DashboardService(DocumentRepository docs,SearchIndexRepository idx,SearchAnalyticsRepository analytics){this.docs=docs;this.idx=idx;this.analytics=analytics;}
 public DashboardResponse dashboard(){long q=analytics.count(), c=analytics.countByCacheHitTrue(); Double avg=analytics.averageLatency(); double hit=q==0?0:Math.round(((double)c/q)*10000.0)/100.0; return new DashboardResponse(docs.count(),idx.count(),q,avg==null?0:Math.round(avg*100.0)/100.0,hit,"READY");}
}
