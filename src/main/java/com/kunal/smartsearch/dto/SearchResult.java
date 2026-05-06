package com.kunal.smartsearch.dto;
public class SearchResult{
 private Long documentId; private String title; private String snippet; private String category; private double score; private double keywordScore; private double semanticScore; private double recencyScore; private double popularityScore; private String explanation;
 public Long getDocumentId(){return documentId;} public void setDocumentId(Long documentId){this.documentId=documentId;} public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
 public String getSnippet(){return snippet;} public void setSnippet(String snippet){this.snippet=snippet;} public String getCategory(){return category;} public void setCategory(String category){this.category=category;}
 public double getScore(){return score;} public void setScore(double score){this.score=score;} public double getKeywordScore(){return keywordScore;} public void setKeywordScore(double keywordScore){this.keywordScore=keywordScore;}
 public double getSemanticScore(){return semanticScore;} public void setSemanticScore(double semanticScore){this.semanticScore=semanticScore;} public double getRecencyScore(){return recencyScore;} public void setRecencyScore(double recencyScore){this.recencyScore=recencyScore;}
 public double getPopularityScore(){return popularityScore;} public void setPopularityScore(double popularityScore){this.popularityScore=popularityScore;} public String getExplanation(){return explanation;} public void setExplanation(String explanation){this.explanation=explanation;}
}
