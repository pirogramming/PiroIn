package com.example.Piroin.project.domain.user.service;

import com.example.Piroin.project.domain.user.entity.User;
import com.example.Piroin.project.domain.user.exception.InvalidLoginException;
import com.example.Piroin.project.domain.user.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    private UserRepository userRepository;
    private UserService userService;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        userService = new UserService(userRepository);
    }

    private User createUser(Long id, String name, String password) {
        return User.builder()
                .id(id)
                .name(name)
                .password(password)
                .build();
    }

    @Test
    void 일반회원_로그인_성공() {
        User user = createUser(1L, "테스트회원", "1234");

        when(userRepository.findAllByName("테스트회원"))
                .thenReturn(List.of(user));

        assertEquals(1L,
                userService.login("테스트회원", "1234").getId());
    }

    @Test
    void 동명이인_각각_로그인_성공() {
        User first = createUser(1L, "동명이인", "1234");
        User second = createUser(2L, "동명이인", "5678");

        when(userRepository.findAllByName("동명이인"))
                .thenReturn(List.of(first, second));

        assertEquals(1L,
                userService.login("동명이인", "1234").getId());

        assertEquals(2L,
                userService.login("동명이인", "5678").getId());
    }

    @Test
    void 잘못된_비밀번호_로그인_실패() {
        User user = createUser(1L, "테스트회원", "1234");

        when(userRepository.findAllByName("테스트회원"))
                .thenReturn(List.of(user));

        assertThrows(InvalidLoginException.class,
                () -> userService.login("테스트회원", "9999"));
    }

    @Test
    void 존재하지_않는_회원_로그인_실패() {
        when(userRepository.findAllByName("없는회원"))
                .thenReturn(List.of());

        assertThrows(InvalidLoginException.class,
                () -> userService.login("없는회원", "1234"));
    }

    @Test
    void 이름과_비밀번호가_모두_동일하면_로그인_실패() {
        User first = createUser(1L, "동명이인", "1234");
        User second = createUser(2L, "동명이인", "1234");

        when(userRepository.findAllByName("동명이인"))
                .thenReturn(List.of(first, second));

        assertThrows(InvalidLoginException.class,
                () -> userService.login("동명이인", "1234"));
    }
}