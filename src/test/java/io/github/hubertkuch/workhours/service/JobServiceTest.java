package io.github.hubertkuch.workhours.service;

import io.github.hubertkuch.workhours.domain.Job;
import io.github.hubertkuch.workhours.domain.User;
import io.github.hubertkuch.workhours.domain.model.AuthProvider;
import io.github.hubertkuch.workhours.repository.JobRepository;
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
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Testcontainers
class JobServiceTest {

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
    private JobService jobService;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    void updateJob() {
        // given
        User user = new User("test@example.com", "Test User", AuthProvider.GOOGLE);
        user = userRepository.save(user);
        Job job = new Job(user, "Old Name", new BigDecimal("10.00"), "#000000");
        job = jobRepository.save(job);
        UUID jobId = job.getId();

        // when
        Job updatedJob = jobService.updateJob(jobId, "New Name", new BigDecimal("20.00"));

        // then
        assertEquals("New Name", updatedJob.getName());
        assertEquals(new BigDecimal("20.00"), updatedJob.getRate());
    }
}
