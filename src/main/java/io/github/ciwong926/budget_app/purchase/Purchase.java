package io.github.ciwong926.budget_app.purchase;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
@Table(name = "purchases")
public class Purchase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "month_sheet_id", nullable = false)
    private Long monthSheetId;

    @Column(name = "category_id", nullable = false)
    private Long categoryId;

    @Column(length = 200, nullable = false)
    private String title;

    @Column(length = 200)
    private String merchant;

    @Column(precision = 12, scale = 2, nullable = false)
    private BigDecimal amount;

    @Column(name = "logged_at", nullable = false)
    private Instant loggedAt = Instant.now();

    @Column(nullable = false, length = 10)
    @Enumerated(EnumType.STRING)
    private PurchaseSource source = PurchaseSource.MANUAL;

    // No-arg constructor for JPA only; protected so my code must use the public constructor
    protected Purchase() {

    }

    // Constructor for Purchase
    public Purchase(Long userId, Long monthSheetId, Long categoryId, String title, BigDecimal amount) {
        this.userId = userId;
        this.monthSheetId = monthSheetId;
        this.categoryId = categoryId;
        this.title = title;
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
    public Long getCategoryId() {
        return categoryId;
    }
    public String getTitle() {
        return title;
    }
    public String getMerchant() {
        return merchant;
    }
    public BigDecimal getAmount() {
        return amount;
    }
    public Instant getLoggedAt() {
        return loggedAt;
    }
    public PurchaseSource getSource() {
        return source;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setMerchant(String merchant) {
        this.merchant = merchant;
    }
    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
    public void setLoggedAt(Instant loggedAt) {
        this.loggedAt = loggedAt;
    }
    public void setSource(PurchaseSource source) {
        this.source = source;
    }
}
