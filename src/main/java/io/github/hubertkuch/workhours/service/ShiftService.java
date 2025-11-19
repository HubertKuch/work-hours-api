package io.github.hubertkuch.workhours.service;

import io.github.hubertkuch.workhours.domain.Shift;
import io.github.hubertkuch.workhours.repository.ShiftRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@Transactional
public class ShiftService {

    private final ShiftRepository shiftRepository;

    public ShiftService(ShiftRepository shiftRepository) {
        this.shiftRepository = shiftRepository;
    }

    public Shift updateShiftEndTime(UUID id, Instant endTime) {
        Shift shift = shiftRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Shift not found with id: " + id));
        shift.updateEndTime(endTime);
        return shift;
    }

    public Shift disassociateJobFromShift(UUID id) {
        Shift shift = shiftRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Shift not found with id: " + id));
        shift.disassociateJob();
        return shift;
    }
}
