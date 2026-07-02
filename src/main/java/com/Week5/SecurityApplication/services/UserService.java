package com.Week5.SecurityApplication.services;

import com.Week5.SecurityApplication.dto.LoginDto;
import com.Week5.SecurityApplication.dto.SignupDto;
import com.Week5.SecurityApplication.dto.UserDto;
import com.Week5.SecurityApplication.entities.User;
import com.Week5.SecurityApplication.exceptions.ResourceNotFoundException;
import com.Week5.SecurityApplication.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.lang.module.ResolutionException;
import java.util.Optional;


@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username).orElseThrow(()->new ResourceNotFoundException("user not found"));
    }

    public User getUserById(Long userid){

        return userRepository.findById(userid).orElseThrow(()->new ResourceNotFoundException("user not found"));
    }

    public User getUserByEmail(String email){
        return userRepository.findByEmail(email).orElse(null);
    }
    public UserDto signup(SignupDto signupDto) {
        Optional<User> user=userRepository.findByEmail(signupDto.getEmail());
        if(user.isPresent())throw new BadCredentialsException("User with this email already exists");
        User tobecreated=modelMapper.map(signupDto,User.class);
        tobecreated.setPassword(passwordEncoder.encode(tobecreated.getPassword()));
        User saveduser=userRepository.save(tobecreated);
        return modelMapper.map(saveduser, UserDto.class);

    }


    public User save(User newUser) {
        return userRepository.save(newUser);
    }
}
