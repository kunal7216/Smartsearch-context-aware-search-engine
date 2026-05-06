package com.kunal.smartsearch.dto;
import jakarta.validation.constraints.NotBlank;
public class DocumentRequest{
 @NotBlank private String title; @NotBlank private String content; private String category; private String author; private Integer popularity;
 public String getTitle(){return title;} public void setTitle(String title){this.title=title;} public String getContent(){return content;} public void setContent(String content){this.content=content;}
 public String getCategory(){return category;} public void setCategory(String category){this.category=category;} public String getAuthor(){return author;} public void setAuthor(String author){this.author=author;} public Integer getPopularity(){return popularity;} public void setPopularity(Integer popularity){this.popularity=popularity;}
}
