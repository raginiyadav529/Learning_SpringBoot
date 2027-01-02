package com.ragini.service;

import com.ragini.dto.UserRegisterRequestDto;
import com.ragini.dto.UserRegisterResponseDto;
import com.ragini.entity.Role;
import com.ragini.entity.UserEntity;
import com.ragini.repository.RoleRepository;
import com.ragini.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class AuthService {

    private UserRepository userRepository ;
    private PasswordEncoder passwordEncoder ;
    private RoleRepository roleRepository ;

    public AuthService(UserRepository userRepository ,
                       RoleRepository roleRepository, PasswordEncoder passwordEncoder){

        this.userRepository = userRepository ;
        this.passwordEncoder = passwordEncoder ;
        this.roleRepository = roleRepository ;
    }

    public UserRegisterResponseDto register(UserRegisterRequestDto userRegisterRequestDto) {

        UserEntity user = new UserEntity();

        String encodedPassword =
                passwordEncoder.encode(userRegisterRequestDto.getPassword()) ;

        user.setUsername(userRegisterRequestDto.getUsername());
        user.setPassword(encodedPassword);
        user.setEnabled(true);

        Role role = roleRepository.findByName("ROLE_USER").get() ;
        user.getRoles().add(role) ;

        userRepository.save(user);

        UserRegisterResponseDto responseDto = new UserRegisterResponseDto();

        responseDto.setUsername(user.getUsername());
        responseDto.setMessage("User saves successfully !");

        return responseDto ;
    }

    public Boolean login(UserRegisterRequestDto requestDto) {

        Optional<UserEntity> userOptional = userRepository
                .findByUsername(requestDto.getUsername());

        UserEntity userEntity = userOptional.get();
        String encodedPassword = userEntity.getPassword(); // DB stored password

        return passwordEncoder.matches(requestDto.getPassword(), encodedPassword) ;

    }
}
