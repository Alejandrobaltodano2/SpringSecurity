package com.springsecurity.Secutiry;

import com.springsecurity.Repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@AllArgsConstructor
@Service
@Transactional

public class CustomerUserDetails { // implements UserDetailsService {

    /*
    private final CustomerRepository customerRepository;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return this.customerRepository.findByEmail(username).map(
                customerEntity -> {
                 var autorities = List.of(new SimpleGrantedAuthority(customerEntity.getRole()));
                 return new User(customerEntity.getEmail(),customerEntity.getPassword(),autorities);
                }
        ).orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }*/
}
