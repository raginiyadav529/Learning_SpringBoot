package com.ragini.controller;

import com.ragini.dto.UserRegisterRequestDto;
import com.ragini.dto.UserRegisterResponseDto;
import com.ragini.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private AuthService authService;

    public UserController(AuthService authService){

        this.authService = authService ;
    }

    private PasswordEncoder passwordEncoder = new BCryptPasswordEncoder() ;

    @GetMapping("/hello")
    public String helloUser(){

        System.out.println(passwordEncoder.encode("secret@123"));
        System.out.println(passwordEncoder.encode("secret@123"));
        System.out.println(passwordEncoder.matches("secret@123" , "$2a$10$IWOhSpmsGeUCGlxZF0N5QeiPN5xO2mqOoUkS2AfIMljQBt3vjH5fW"));
        return "Hello User !" ;
    }

    @PostMapping("/register")
    public ResponseEntity<UserRegisterResponseDto> register(
            @RequestBody UserRegisterRequestDto userRegisterRequestDto){

      UserRegisterResponseDto responseDto =
              authService.register(userRegisterRequestDto);

      return ResponseEntity.ok(responseDto);
    }

    @PostMapping("/login")
    public ResponseEntity<Boolean> login(
            @RequestBody UserRegisterRequestDto requestDto) {

      Boolean login = authService.login(requestDto);

      return ResponseEntity.ok(login) ;
    }

    @GetMapping("/csrfToken")
    public CsrfToken getCsrfToken(CsrfToken csrfToken){

        return csrfToken ;
    }
}


/***
 *
 *  Spring security - Registration and login
 *
 * ***/