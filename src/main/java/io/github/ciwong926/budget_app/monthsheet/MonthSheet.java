package io.github.ciwong926.budget_app.monthsheet;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "month_sheets")
public class MonthSheet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @JdbcTypeCode(SqlTypes.CHAR)
    @Column(name = "year_month", nullable = false, length = 7)
    private String yearMonth;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal income = BigDecimal.ZERO;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    // No-arg constructor for JPA only; protected so my code must use the public constructor
    protected MonthSheet() {

    }

    // Constructor for MonthSheet
    public MonthSheet(Long userId, String yearMonth) {
        this.userId = userId;
        this.yearMonth = yearMonth;
    }

    // Getters & setters
    public Long getId() {
        return id;
    }
    public Long getUserId() {
        return userId;
    }
    public String getYearMonth() {
        return yearMonth;
    }
    public BigDecimal getIncome() {
        return income;
    }
    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setIncome(BigDecimal income) {
        this.income = income;
    }
}
