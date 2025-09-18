package com.gnanesh.polyblog.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
public class Post {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  private String title;
  @Column(length=10000) private String content;
  private String language; // en, hi, te, etc.
  private LocalDateTime createdAt = LocalDateTime.now();
  public Post(){}
  public Post(String title, String content, String language){this.title=title;this.content=content;this.language=language;}
  public Long getId(){return id;}
  public String getTitle(){return title;} public void setTitle(String v){this.title=v;}
  public String getContent(){return content;} public void setContent(String v){this.content=v;}
  public String getLanguage(){return language;} public void setLanguage(String v){this.language=v;}
  public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){this.createdAt=v;}
}
