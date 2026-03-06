package com.springsecurity.Controller;

import com.springsecurity.Entity.JWTRequest;
import com.springsecurity.Entity.JWTResponse;
import com.springsecurity.services.JwtService;
import com.springsecurity.services.JwtUserDetailService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class AuthController {
    private final AuthenticationManager authenticationManager;
    private final JwtUserDetailService jwtUserDetailService;
    private final JwtService jwtService;

    @PostMapping("/authenticate")
    public ResponseEntity<?>postToken(@RequestBody JWTRequest request){
        authenticate(request);
        final var userDetails = jwtUserDetailService.loadUserByUsername(request.getUsername());
        final String token = this.jwtService.generateToken(userDetails);
        return ResponseEntity.ok(new JWTResponse(token));

    }

    private void authenticate(JWTRequest jwtRequest)
    {
        try {
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(jwtRequest.getUsername(),jwtRequest.getPassword()));


        }catch (BadCredentialsException | DisabledException e)
        {
            throw new RuntimeException(e.getMessage());
        }

    }


}
