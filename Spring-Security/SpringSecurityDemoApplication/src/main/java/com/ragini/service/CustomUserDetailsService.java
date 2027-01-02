package com.ragini.service;


import com.ragini.entity.CustomUserDetails;
import com.ragini.entity.UserEntity;
import com.ragini.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class CustomUserDetailsService implements UserDetailsService {

    private UserRepository userRepository ;

    public CustomUserDetailsService(UserRepository userRepository){

        this.userRepository = userRepository ;
    }


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        UserEntity userEntity = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(
                        "User not found !"
                ));

        return new CustomUserDetails(userEntity) ;
    }
}



