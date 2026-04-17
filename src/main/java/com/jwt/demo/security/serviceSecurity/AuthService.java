package com.jwt.demo.security.serviceSecurity;

import com.jwt.demo.dto.LoginRequestDto;
import com.jwt.demo.dto.LoginResponseDto;
import com.jwt.demo.dto.SignupResponseDto;
import com.jwt.demo.entity.User;
import com.jwt.demo.repository.UserRepository;
import com.jwt.demo.security.AuthUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {

        Authentication authentication=authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUserName() , loginRequestDto.getPassword())
        );

        User user=(User) authentication.getPrincipal();
        String token=authUtil.generateAccessToken(user);

        return new LoginResponseDto(token , user.getId());
    }

    public SignupResponseDto signup(LoginRequestDto signupRequestDto) {
            User user=userRepository.findByUserName(signupRequestDto.getUserName()).orElse(null);
             if(user !=null) throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "User already exists"
        );
             user=userRepository.save(User.builder()
                     .userName(signupRequestDto.getUserName())
                     .password(passwordEncoder.encode(signupRequestDto.getPassword()))
                     .build()
             );
             return new SignupResponseDto(user.getId() , user.getUsername() );
    }
}
