package io.github.hubertkuch.workhours.service;

import io.github.hubertkuch.workhours.domain.Break;
import io.github.hubertkuch.workhours.domain.Job;
import io.github.hubertkuch.workhours.domain.Shift;
import io.github.hubertkuch.workhours.domain.User;
import io.github.hubertkuch.workhours.domain.model.AuthProvider;
import io.github.hubertkuch.workhours.repository.BreakRepository;
import io.github.hubertkuch.workhours.repository.JobRepository;
import io.github.hubertkuch.workhours.repository.ShiftRepository;
import io.github.hubertkuch.workhours.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Testcontainers
class BreakServiceTest {

    @Container
    static MySQLContainer<?> mySQLContainer = new MySQLContainer<>("mysql:8.0")
            .withDatabaseName("workhours_db")
            .withUsername("user")
            .withPassword("user");

    @DynamicPropertySource
    static void dynamicProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", mySQLContainer::getJdbcUrl);
        registry.add("spring.datasource.username", mySQLContainer::getUsername);
        registry.add("spring.datasource.password", mySQLContainer::getPassword);
    }

    @Autowired
    private BreakService breakService;

    @Autowired
    private BreakRepository breakRepository;

    @Autowired
    private ShiftRepository shiftRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void updateBreakEndTime() {
        // given
        User user = new User("test@example.com", "Test User", AuthProvider.GOOGLE);
        user = userRepository.save(user);
        Job job = new Job(user, "Test Job", new BigDecimal("10.00"), "#000000");
        job = jobRepository.save(job);
        Shift shift = new Shift(user, job, Instant.now(), null);
        shift = shiftRepository.save(shift);
        Break breakEntity = new Break(shift, Instant.now(), null, false);
        breakEntity = breakRepository.save(breakEntity);
        UUID breakId = breakEntity.getId();
        Instant endTime = Instant.now();

        // when
        Break updatedBreak = breakService.updateBreakEndTime(breakId, endTime);

        // then
        assertEquals(endTime, updatedBreak.getEndTime());
    }
}
