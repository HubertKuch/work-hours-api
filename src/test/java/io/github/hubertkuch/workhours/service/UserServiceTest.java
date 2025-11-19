package io.github.hubertkuch.workhours.service;

import io.github.hubertkuch.workhours.domain.User;
import io.github.hubertkuch.workhours.domain.model.AuthProvider;
import io.github.hubertkuch.workhours.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MySQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
@Testcontainers
class UserServiceTest {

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
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @Test
    void updateUserName() {
        // given
        User user = new User("test@example.com", "Old Name", AuthProvider.GOOGLE);
        user = userRepository.save(user);
        UUID userId = user.getId();

        // when
        User updatedUser = userService.updateUserName(userId, "New Name");

        // then
        assertEquals("New Name", updatedUser.getName());
    }
}
