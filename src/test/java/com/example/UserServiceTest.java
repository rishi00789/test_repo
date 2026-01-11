package com.example;

import com.example.entity.User;
import com.example.repository.UserRepository;
import com.example.service.UserService;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.*;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UserServiceTest {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    private User testUser;

    @Before
    public void setUp() {
        testUser = new User();
        testUser.setUsername("testuser");
        testUser.setEmail("test@example.com");
        testUser.setPassword("password123");
    }

    @Test
    public void testCreateUser() {
        User createdUser = userService.createUser(testUser);
        assertNotNull(createdUser.getId());
        assertEquals("testuser", createdUser.getUsername());
    }

    @Test
    public void testGetUserById() {
        User createdUser = userService.createUser(testUser);
        User retrievedUser = userService.getUserById(createdUser.getId());
        assertEquals(createdUser.getId(), retrievedUser.getId());
    }

    @Test
    public void testUpdateUser() {
        User createdUser = userService.createUser(testUser);
        createdUser.setEmail("newemail@example.com");
        User updatedUser = userService.updateUser(createdUser.getId(), createdUser);
        assertEquals("newemail@example.com", updatedUser.getEmail());
    }

    @Test
    public void testDeleteUser() {
        User createdUser = userService.createUser(testUser);
        userService.deleteUser(createdUser.getId());
        assertFalse(userRepository.existsById(createdUser.getId()));
    }

    @Test
    public void testDuplicateUsername() {
        userService.createUser(testUser);
        User duplicateUser = new User();
        duplicateUser.setUsername("testuser");
        duplicateUser.setEmail("different@example.com");
        duplicateUser.setPassword("password123");
        
        assertThrows(IllegalArgumentException.class, () -> userService.createUser(duplicateUser));
    }
}
