package com.example.demo.controllers;

import com.example.demo.dto.UserChangeLoginDto;
import com.example.demo.dto.UserLoginRequestDto;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserContoller {

    private final UserService userService;

    public UserContoller(UserService userService) {
        this.userService = userService;
    }

//    @GetMapping("/login")
//    ResponseEntity<String> login (@RequestBody UserLoginRequestDto userLoginRequestDto){
//        boolean success = userService.login(userLoginRequestDto);
//
//        if (success){
//            return ResponseEntity.ok("Login successful");
//        }
//        else{
//            return ResponseEntity.badRequest().build();
//        }
//    }


    @PutMapping("/change")
    ResponseEntity<String> changePassword(@RequestBody UserChangeLoginDto changeLoginDto){
        boolean success = userService.changePassword(changeLoginDto);

        if (success){
            return ResponseEntity.ok("Change password successful");
        }
        else{
            return ResponseEntity.badRequest().build();
        }
    }


}
