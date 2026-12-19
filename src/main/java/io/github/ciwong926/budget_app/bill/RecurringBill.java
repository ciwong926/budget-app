package io.github.ciwong926.budget_app.bill;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "recurring_bills")
public class RecurringBill {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "month_sheet_id", nullable = false)
    private Long monthSheetId;

    @Column(length = 100, nullable = false)
    private String name;

    @Column(precision = 12, scale = 2, nullable = false)
    private BigDecimal amount;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    // No-arg constructor for JPA only; protected so my code must use the public constructor
    protected RecurringBill() {

    }

    // Constructor for RecurringBill
    public RecurringBill(Long userId, Long monthSheetId, String name, BigDecimal amount) {
        this.userId = userId;
        this.monthSheetId = monthSheetId;
        this.name = name;
        this.amount = amount;
    }

    // Getters & setters
    public Long getId() {
        return id;
    }
    public Long getUserId() {
        return userId;
    }
    public Long getMonthSheetId() {
        return monthSheetId;
    }
    public String getName() {
        return name;
    }
    public BigDecimal getAmount() {
        return amount;
    }
    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setName(String name) {
        this.name = name;
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}

