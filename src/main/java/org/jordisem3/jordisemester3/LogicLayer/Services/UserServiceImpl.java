package org.jordisem3.jordisemester3.LogicLayer.Services;



import org.jordisem3.jordisemester3.DataLayer.entity.UserEntity;
import org.jordisem3.jordisemester3.DataLayer.UserRepository;
import org.jordisem3.jordisemester3.Dtos.RegisterRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class UserServiceImpl {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public boolean authenticate(String username, String password) {
        UserEntity user = userRepository.findByUsername(username);
        return user != null && passwordEncoder.matches(password, user.getPassword());
    }

    public Long getUserId(String username) {
        UserEntity user = userRepository.findByUsername(username);
        return user != null ? user.getId() : null;
    }

    public String[] getRoles(String username) {
        UserEntity user = userRepository.findByUsername(username);
        return user != null ? user.getRoles().toArray(new String[0]) : new String[0];
    }
    public boolean userExists(String username) {
        return userRepository.findByUsername(username) != null;
    }
    public void registerUser(RegisterRequest registerRequest) {
        UserEntity newUser = UserEntity.builder()
                .username(registerRequest.getUsername())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .active(registerRequest.isActive())
                .roles(Set.of(registerRequest.getRoles()))
                .build();

        userRepository.save(newUser);
    }
}