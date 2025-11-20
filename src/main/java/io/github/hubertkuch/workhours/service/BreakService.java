package io.github.hubertkuch.workhours.service;

import io.github.hubertkuch.workhours.domain.Break;
import io.github.hubertkuch.workhours.repository.BreakRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@Transactional
public class BreakService {

    private final BreakRepository breakRepository;

    public BreakService(BreakRepository breakRepository) {
        this.breakRepository = breakRepository;
    }

    public Break updateBreakEndTime(UUID id, Instant endTime) {
        Break breakEntity = breakRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Break not found with id: " + id));
        breakEntity.updateEndTime(endTime);
        return breakEntity;
    }
}
