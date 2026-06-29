package org.northernarc.springdata.service;

import jakarta.annotation.PostConstruct;
import org.northernarc.springdata.model.JwtUser;
import org.northernarc.springdata.repository.JwtUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class JwtUserDetailsService implements UserDetailsService {
    @Autowired
    JwtUserRepository jwtUserRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) {
        JwtUser jwtUser = jwtUserRepository.findByUsername(username).orElseThrow(()->new UsernameNotFoundException(
                "User not found: " + username));
        return User.builder()
                .username(jwtUser.getUsername())
                .password(jwtUser.getPassword())
                .roles(jwtUser.getRole())
                .build();
    }

    @PostConstruct
    public void init(){
        jwtUserRepository.deleteAll();
        System.out.println("All previous users deleted from the database.");
        if(jwtUserRepository.findByUsername("user").isEmpty()){
            JwtUser user = new JwtUser();
            user.setUsername("user");
            user.setPassword(passwordEncoder.encode("12345"));
            user.setRole("POSUSER");
            jwtUserRepository.save(user);
        }
        if(jwtUserRepository.findByUsername("admin").isEmpty()){
            JwtUser admin = new JwtUser();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("12345"));
            admin.setRole("ADMIN");
            jwtUserRepository.save(admin);
        }
    }

}