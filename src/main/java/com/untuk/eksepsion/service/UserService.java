package com.untuk.eksepsion.service;

import com.untuk.eksepsion.dto.RegisterUserRequest;
import com.untuk.eksepsion.dto.UpdateUserRequest;
import com.untuk.eksepsion.dto.UserResponse;
import com.untuk.eksepsion.entity.User;
import com.untuk.eksepsion.exception.InfoLevelException;
import com.untuk.eksepsion.repository.UserRepository;
import com.untuk.eksepsion.security.BCrypt;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;

@Slf4j
@RequiredArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;

    private final ValidationService validationService;

    @Transactional
    public void register(RegisterUserRequest request){
        validationService.validate(request);
        if (userRepository.existsById(request.getUsername())){
            throw new InfoLevelException(HttpStatus.BAD_REQUEST, "Username already registered");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(BCrypt.hashpw(request.getPassword(), BCrypt.gensalt()));
        user.setName(request.getName());

        userRepository.save(user);
    }

    public UserResponse get(User user){
        return UserResponse.builder()
                .username(user.getUsername())
                .name(user.getName())
                .build();
    }

    @Transactional
    public UserResponse update(User user, UpdateUserRequest request) {
        validationService.validate(request);

        log.info("REQUEST : {}", request);

        if (Objects.nonNull(request.getName())) {
            user.setName(request.getName());
        }

        if (Objects.nonNull(request.getPassword())) {
            user.setPassword(BCrypt.hashpw(request.getPassword(), BCrypt.gensalt()));
        }

        userRepository.save(user);

        log.info("USER : {}", user.getName());

        return UserResponse.builder()
                .name(user.getName())
                .username(user.getUsername())
                .build();
    }
}
