package io.github.ciwong926.budget_app.category;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "categories")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(length = 100, nullable = false)
    private String name;

    @Column(name = "monthly_limit", precision = 12, scale = 2)
    private BigDecimal monthlyLimit;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    // No-arg constructor for JPA only; protected so my code must use the public constructor
    protected Category() {

    }

    // Constructor for Category
    public Category(Long userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    // Getters & setters
    public Long getId() {
        return id;
    }
    public Long getUserId() {
        return userId;
    }
    public String getName() {
        return name;
    }
    public BigDecimal getMonthlyLimit() {
        return monthlyLimit;
    }
    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setMonthlyLimit(BigDecimal monthlyLimit) {
        this.monthlyLimit = monthlyLimit;
    }
}
