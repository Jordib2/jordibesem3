package org.jordisem3.jordisemester3.Unit;

import org.jordisem3.jordisemester3.DataLayer.UserRepository;
import org.jordisem3.jordisemester3.DataLayer.entity.UserEntity;
import org.jordisem3.jordisemester3.Dtos.RegisterRequest;
import org.jordisem3.jordisemester3.LogicLayer.Services.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;

    private UserEntity sampleUser;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        sampleUser = UserEntity.builder()
                .id(1L)
                .username("testUser")
                .password("encodedPassword")
                .active(true)
                .roles(Set.of("USER"))
                .build();
    }

    @Test
    void authenticate_Success() {
        // Arrange
        when(userRepository.findByUsername("testUser")).thenReturn(sampleUser);
        when(passwordEncoder.matches("password", "encodedPassword")).thenReturn(true);

        // Act
        boolean isAuthenticated = userService.authenticate("testUser", "password");

        // Assert
        assertTrue(isAuthenticated, "User should be authenticated");
        verify(userRepository, times(1)).findByUsername("testUser");
        verify(passwordEncoder, times(1)).matches("password", "encodedPassword");
    }

    @Test
    void authenticate_InvalidCredentials() {
        // Arrange
        when(userRepository.findByUsername("testUser")).thenReturn(sampleUser);
        when(passwordEncoder.matches("wrongPassword", "encodedPassword")).thenReturn(false);

        // Act
        boolean isAuthenticated = userService.authenticate("testUser", "wrongPassword");

        // Assert
        assertFalse(isAuthenticated, "User should not be authenticated");
        verify(userRepository, times(1)).findByUsername("testUser");
        verify(passwordEncoder, times(1)).matches("wrongPassword", "encodedPassword");
    }

    @Test
    void authenticate_UserNotFound() {
        // Arrange
        when(userRepository.findByUsername("unknownUser")).thenReturn(null);

        // Act
        boolean isAuthenticated = userService.authenticate("unknownUser", "password");

        // Assert
        assertFalse(isAuthenticated, "Authentication should fail for unknown user");
        verify(userRepository, times(1)).findByUsername("unknownUser");
    }

    @Test
    void getUserId_Success() {
        // Arrange
        when(userRepository.findByUsername("testUser")).thenReturn(sampleUser);

        // Act
        Long userId = userService.getUserId("testUser");

        // Assert
        assertEquals(1L, userId, "User ID should match");
        verify(userRepository, times(1)).findByUsername("testUser");
    }

    @Test
    void getUserId_UserNotFound() {
        // Arrange
        when(userRepository.findByUsername("unknownUser")).thenReturn(null);

        // Act
        Long userId = userService.getUserId("unknownUser");

        // Assert
        assertNull(userId, "User ID should be null for unknown user");
        verify(userRepository, times(1)).findByUsername("unknownUser");
    }

    @Test
    void getRoles_Success() {
        // Arrange
        when(userRepository.findByUsername("testUser")).thenReturn(sampleUser);

        // Act
        String[] roles = userService.getRoles("testUser");

        // Assert
        assertArrayEquals(new String[]{"USER"}, roles, "Roles should match");
        verify(userRepository, times(1)).findByUsername("testUser");
    }

    @Test
    void getRoles_UserNotFound() {
        // Arrange
        when(userRepository.findByUsername("unknownUser")).thenReturn(null);

        // Act
        String[] roles = userService.getRoles("unknownUser");

        // Assert
        assertArrayEquals(new String[]{}, roles, "Roles should be empty for unknown user");
        verify(userRepository, times(1)).findByUsername("unknownUser");
    }

    @Test
    void userExists_Success() {
        // Arrange
        when(userRepository.findByUsername("testUser")).thenReturn(sampleUser);

        // Act
        boolean exists = userService.userExists("testUser");

        // Assert
        assertTrue(exists, "User should exist");
        verify(userRepository, times(1)).findByUsername("testUser");
    }

    @Test
    void userExists_UserNotFound() {
        // Arrange
        when(userRepository.findByUsername("unknownUser")).thenReturn(null);

        // Act
        boolean exists = userService.userExists("unknownUser");

        // Assert
        assertFalse(exists, "User should not exist");
        verify(userRepository, times(1)).findByUsername("unknownUser");
    }

    @Test
    void registerUser_Success() {
        // Arrange
        RegisterRequest registerRequest = new RegisterRequest(
                "newUser",
                "password",
                true,
                new String[]{"USER"}
        );

        UserEntity newUser = UserEntity.builder()
                .username("newUser")
                .password("encodedPassword")
                .active(true)
                .roles(Set.of("USER"))
                .build();

        when(passwordEncoder.encode("password")).thenReturn("encodedPassword");
        when(userRepository.save(any(UserEntity.class))).thenReturn(newUser);

        // Act
        userService.registerUser(registerRequest);

        // Assert
        verify(passwordEncoder, times(1)).encode("password");
        verify(userRepository, times(1)).save(any(UserEntity.class));
    }
}