package com.untuk.eksepsion.service;

import com.untuk.eksepsion.dto.LoginRequest;
import com.untuk.eksepsion.dto.TokenResponse;
import com.untuk.eksepsion.entity.User;
import com.untuk.eksepsion.exception.InfoLevelException;
import com.untuk.eksepsion.exception.WarnLevelException;
import com.untuk.eksepsion.repository.UserRepository;
import com.untuk.eksepsion.security.BCrypt;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    private final ValidationService validationService;

    @Transactional
    public TokenResponse login(LoginRequest request){
    validationService.validate(request);

        User user = userRepository.findById(request.getUsername())
                .orElseThrow(() -> new InfoLevelException(HttpStatus.UNAUTHORIZED, "Username or password wrong"));

        if (BCrypt.checkpw(request.getPassword(), user.getPassword())){
            user.setToken(UUID.randomUUID().toString());
            user.setTokenExpiredAt(next30Dayas());
            userRepository.save(user);

            return TokenResponse.builder()
                    .token(user.getToken())
                    .expiredAt(user.getTokenExpiredAt())
                    .build();
        }else {
            throw new WarnLevelException(HttpStatus.UNAUTHORIZED, "username or password wrong");
        }
    }

    private Long next30Dayas(){
        return System.currentTimeMillis() + (1000L * 60 * 60 * 24 * 30);
    }

    @Transactional
    public void logout(User user){
        user.setToken(null);
        user.setTokenExpiredAt(null);

        userRepository.save(user);
    }



}
