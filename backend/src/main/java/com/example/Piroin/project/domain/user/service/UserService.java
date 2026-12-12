package com.example.Piroin.project.domain.user.service;

import com.example.Piroin.project.domain.user.entity.User;
import com.example.Piroin.project.domain.user.exception.InvalidLoginException;
import com.example.Piroin.project.domain.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    // 로그인
    public User login(String name, String password) {

        List<User> users = userRepository.findAllByName(name);

        List<User> matchedUsers = users.stream()
                .filter(user -> user.getPassword().equals(password))
                .toList();

        if (matchedUsers.size() != 1) {
            throw new InvalidLoginException(
                    "로그인 정보가 올바르지 않습니다.");
        }

        return matchedUsers.get(0);
    }

    // 부원 목록 조회
}