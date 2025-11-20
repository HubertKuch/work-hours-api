package io.github.hubertkuch.workhours.repository;

import io.github.hubertkuch.workhours.domain.Break;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface BreakRepository extends JpaRepository<Break, UUID> {
}
