package io.github.hubertkuch.workhours.domain;

import io.github.hubertkuch.workhours.domain.model.Theme;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "user_settings")
public class UserSettings {

    @Id
    @Column(name = "user_id", updatable = false, nullable = false)
    @JdbcTypeCode(SqlTypes.BINARY)
    private UUID userId;

    @OneToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id", insertable = false, updatable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    private Theme theme;

    private String currency;

    @Column(name = "overtime_threshold")
    private Integer overtimeThreshold;

    @Column(name = "overtime_multiplier")
    private BigDecimal overtimeMultiplier;

    // Constructors
    public UserSettings() {
    }

    public UserSettings(User user, Theme theme, String currency, Integer overtimeThreshold, BigDecimal overtimeMultiplier) {
        this.user = user;
        this.userId = user.getId();
        this.theme = theme;
        this.currency = currency;
        this.overtimeThreshold = overtimeThreshold;
        this.overtimeMultiplier = overtimeMultiplier;
    }

    // Getters
    public UUID getUserId() {
        return userId;
    }

    public User getUser() {
        return user;
    }

    public Theme getTheme() {
        return theme;
    }

    public String getCurrency() {
        return currency;
    }

    public Integer getOvertimeThreshold() {
        return overtimeThreshold;
    }

    public BigDecimal getOvertimeMultiplier() {
        return overtimeMultiplier;
    }
}

