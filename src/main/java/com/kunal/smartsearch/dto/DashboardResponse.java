package com.kunal.smartsearch.dto;
public class DashboardResponse{
 private long totalDocuments,indexEntries,totalQueries; private double averageLatencyMs,cacheHitRate; private String status;
 public DashboardResponse(long d,long i,long q,double a,double c,String s){totalDocuments=d;indexEntries=i;totalQueries=q;averageLatencyMs=a;cacheHitRate=c;status=s;}
 public long getTotalDocuments(){return totalDocuments;} public long getIndexEntries(){return indexEntries;} public long getTotalQueries(){return totalQueries;} public double getAverageLatencyMs(){return averageLatencyMs;} public double getCacheHitRate(){return cacheHitRate;} public String getStatus(){return status;}
}
