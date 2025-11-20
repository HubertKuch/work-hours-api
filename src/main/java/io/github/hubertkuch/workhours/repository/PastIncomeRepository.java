package io.github.hubertkuch.workhours.repository;

import io.github.hubertkuch.workhours.domain.PastIncome;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PastIncomeRepository extends JpaRepository<PastIncome, UUID> {
}
