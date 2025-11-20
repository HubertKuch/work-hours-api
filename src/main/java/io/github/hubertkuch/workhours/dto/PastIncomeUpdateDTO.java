package io.github.hubertkuch.workhours.dto;

import io.github.hubertkuch.workhours.domain.model.PastIncomeType;

import java.math.BigDecimal;
import java.time.LocalDate;

public record PastIncomeUpdateDTO(
        BigDecimal amount,
        LocalDate date,
        String description,
        PastIncomeType entryType
) {
}
