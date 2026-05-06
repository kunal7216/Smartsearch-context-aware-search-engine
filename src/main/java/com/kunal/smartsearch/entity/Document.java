package com.kunal.smartsearch.entity;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="documents", indexes={@Index(name="idx_title",columnList="title"),@Index(name="idx_category",columnList="category")})
public class Document{
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String title; @Column(length=8000) private String content; private String category; private String author; private int popularity; private LocalDateTime createdAt; private LocalDateTime updatedAt;
 public Long getId(){return id;} public void setId(Long id){this.id=id;} public String getTitle(){return title;} public void setTitle(String title){this.title=title;}
 public String getContent(){return content;} public void setContent(String content){this.content=content;} public String getCategory(){return category;} public void setCategory(String category){this.category=category;}
 public String getAuthor(){return author;} public void setAuthor(String author){this.author=author;} public int getPopularity(){return popularity;} public void setPopularity(int popularity){this.popularity=popularity;}
 public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime createdAt){this.createdAt=createdAt;} public LocalDateTime getUpdatedAt(){return updatedAt;} public void setUpdatedAt(LocalDateTime updatedAt){this.updatedAt=updatedAt;}
}
