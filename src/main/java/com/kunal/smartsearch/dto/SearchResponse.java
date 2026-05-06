package com.kunal.smartsearch.dto;
import java.util.*;
public class SearchResponse{
 private String query; private List<String> normalizedTokens; private List<String> expandedTokens; private boolean cacheHit; private long latencyMs; private int totalResults; private List<SearchResult> results;
 public SearchResponse(String query,List<String> normalizedTokens,List<String> expandedTokens,boolean cacheHit,long latencyMs,int totalResults,List<SearchResult> results){this.query=query;this.normalizedTokens=normalizedTokens;this.expandedTokens=expandedTokens;this.cacheHit=cacheHit;this.latencyMs=latencyMs;this.totalResults=totalResults;this.results=results;}
 public String getQuery(){return query;} public List<String> getNormalizedTokens(){return normalizedTokens;} public List<String> getExpandedTokens(){return expandedTokens;} public boolean isCacheHit(){return cacheHit;} public long getLatencyMs(){return latencyMs;} public int getTotalResults(){return totalResults;} public List<SearchResult> getResults(){return results;}
}
