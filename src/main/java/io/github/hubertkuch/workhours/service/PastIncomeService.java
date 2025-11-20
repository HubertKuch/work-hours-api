package io.github.hubertkuch.workhours.service;

import io.github.hubertkuch.workhours.domain.PastIncome;
import io.github.hubertkuch.workhours.dto.PastIncomeUpdateDTO;
import io.github.hubertkuch.workhours.repository.PastIncomeRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class PastIncomeService {

    private final PastIncomeRepository pastIncomeRepository;

    public PastIncomeService(PastIncomeRepository pastIncomeRepository) {
        this.pastIncomeRepository = pastIncomeRepository;
    }

    public PastIncome updatePastIncome(UUID id, PastIncomeUpdateDTO dto) {
        PastIncome pastIncome = pastIncomeRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("PastIncome not found with id: " + id));

        pastIncome.update(dto);
        return pastIncome;
    }
}
