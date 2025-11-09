package com.example.demo.service;

import com.example.demo.dto.UserChangeLoginDto;
import com.example.demo.dto.UserLoginRequestDto;
import com.example.demo.entities.Role;
import com.example.demo.entities.User;
import com.example.demo.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository , PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User createUser(String username, String rawPassword, Role role) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setActive(true);
        user.setRole(role);

        return userRepository.save(user);
    }


    @Override
    public boolean login(UserLoginRequestDto userLoginRequestDto) {
        Optional<User> userOpt = userRepository.findByUsername(userLoginRequestDto.getUsername());
        User user = userOpt.orElseThrow(() -> new IllegalArgumentException("No such user"));

        // ✅ Compare properly
        if (passwordEncoder.matches(userLoginRequestDto.getPassword(), user.getPassword())) {
            return true;
        } else {
            return false;
        }
    }


    @Override
    public boolean changePassword(UserChangeLoginDto changeLoginDto) {


        if(userRepository.findByUsername(changeLoginDto.getUsername()).isPresent()){
            Optional<User> user = userRepository.findByUsername(changeLoginDto.getUsername());

            if(user.get().getPassword().equals(changeLoginDto.getOldPassword())){
                user.get().setPassword(changeLoginDto.getNewPassword());

                userRepository.save(user.get());
                return true;
            }
            else {
                return false;
            }

        }

        else {
            throw new IllegalArgumentException("no such user");
        }


    }
}
