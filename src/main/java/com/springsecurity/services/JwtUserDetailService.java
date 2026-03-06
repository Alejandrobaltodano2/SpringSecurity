package com.springsecurity.services;

import com.springsecurity.Repository.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class JwtUserDetailService implements UserDetailsService {

    private final CustomerRepository customerRepository;


    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return customerRepository.findByEmail(username).map(customer -> {
            final var autorities  =  customer.getRoles().stream()
                    .map(role-> new SimpleGrantedAuthority(role.getName())).toList();
            return new User(customer.getEmail(),customer.getPassword(),autorities);
        }).orElseThrow(()-> new UsernameNotFoundException("User not exists"));

    }
}
