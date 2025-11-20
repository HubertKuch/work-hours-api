package io.github.hubertkuch.workhours.domain;

import io.github.hubertkuch.workhours.domain.model.PastIncomeType;
import io.github.hubertkuch.workhours.dto.PastIncomeUpdateDTO;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "past_incomes")
public class PastIncome {

    @Id
    @GeneratedValue(generator = "UUID")
    @GenericGenerator(name = "UUID", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(updatable = false, nullable = false)
    @JdbcTypeCode(SqlTypes.BINARY)
    private UUID id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "job_id")
    private Job job;

    @Column(nullable = false)
    private BigDecimal amount;

    @Column(nullable = false)
    private LocalDate date;

    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "entry_type", nullable = false)
    private PastIncomeType entryType;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    // Constructors
    public PastIncome() {
    }

    public PastIncome(User user, Job job, BigDecimal amount, LocalDate date, String description, PastIncomeType entryType) {
        this.user = user;
        this.job = job;
        this.amount = amount;
        this.date = date;
        this.description = description;
        this.entryType = entryType;
    }

    @PrePersist
    protected void onCreate() {
        createdAt = Instant.now();
        updatedAt = Instant.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = Instant.now();
    }

    // Getters
    public UUID getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    public Job getJob() {
        return job;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public PastIncomeType getEntryType() {
        return entryType;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    // Setters (for update operations)
    protected void setJob(Job job) {
        this.job = job;
    }

    protected void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    protected void setDate(LocalDate date) {
        this.date = date;
    }

    protected void setDescription(String description) {
        this.description = description;
    }

    protected void setEntryType(PastIncomeType entryType) {
        this.entryType = entryType;
    }

    public void update(PastIncomeUpdateDTO dto) {
        if (dto.amount() != null) {
            setAmount(dto.amount());
        }

        if (dto.date() != null) {
            setDate(dto.date());
        }

        if (dto.description() != null) {
            setDescription(dto.description());
        }

        if (dto.entryType() != null) {
            setEntryType(dto.entryType());
        }
    }
}

