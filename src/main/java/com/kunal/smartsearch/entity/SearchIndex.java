package com.kunal.smartsearch.entity;
import jakarta.persistence.*;
@Entity @Table(name="search_index", indexes={@Index(name="idx_token",columnList="token"),@Index(name="idx_doc",columnList="documentId")})
public class SearchIndex{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; private String token; private Long documentId; private int frequency; private boolean titleToken;
 public SearchIndex(){} public SearchIndex(String token,Long documentId,int frequency,boolean titleToken){this.token=token;this.documentId=documentId;this.frequency=frequency;this.titleToken=titleToken;}
 public Long getId(){return id;} public String getToken(){return token;} public Long getDocumentId(){return documentId;} public int getFrequency(){return frequency;} public boolean isTitleToken(){return titleToken;}
}
