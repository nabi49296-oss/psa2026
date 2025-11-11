package com.hmsapps.service;

import com.hmsapps.entity.User;
import com.hmsapps.payload.LoginDto;
import com.hmsapps.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCrypt;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private UserRepository userRepository;

    public UserService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public Boolean verifyLogin(
            LoginDto loginDto

    ){
        Optional<User> opUser = userRepository.findByUsername(loginDto.getUsername());
        if (opUser.isPresent()){
            User user = opUser.get();
            if (BCrypt.checkpw(loginDto.getPassword(),user.getPassword())){
             return true;
        }else {
                return false;
            }
        }
        return false;
    }
}
