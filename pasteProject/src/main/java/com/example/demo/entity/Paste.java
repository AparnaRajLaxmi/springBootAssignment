package com.example.demo.entity;

	import jakarta.persistence.*;
	import java.time.LocalDateTime;

		@Entity
		@Table(name = "pastes")
		public class Paste {

		    @Id
		    @GeneratedValue(strategy = GenerationType.IDENTITY)
		    private Long id;

		    @Column(columnDefinition = "TEXT")
		    private String content;

		    private LocalDateTime createdAt;
		    private LocalDateTime expiresAt;

		    private Integer maxViews;
		    private Integer currentViews;

		    public Long getId() { return id; }
		    public String getContent() { return content; }
		    public LocalDateTime getExpiresAt() { return expiresAt; }
		    public Integer getMaxViews() { return maxViews; }
		    public Integer getCurrentViews() { return currentViews; }

		    public void setContent(String content) { this.content = content; }
		    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
		    public void setExpiresAt(LocalDateTime expiresAt) { this.expiresAt = expiresAt; }
		    public void setMaxViews(Integer maxViews) { this.maxViews = maxViews; }
		    public void setCurrentViews(Integer currentViews) { this.currentViews = currentViews; }
		}






