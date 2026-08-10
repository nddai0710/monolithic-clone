package vn.daijava.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import vn.daijava.controller.request.AuthenticationRequest;
import vn.daijava.controller.request.AuthenticationResponse;
import vn.daijava.exception.ResourceNotFoundException;
import vn.daijava.model.UserEntity;
import vn.daijava.repository.UserRepository;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthenticaitonService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        log.info("User authentication: " + request.getUsername());

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword())
        );

        UserEntity user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new ResourceNotFoundException("Not found user"));

        String jwtToken = jwtService.generateToken(user);

        log.info("Token successfully created for user: {}", request.getUsername());

        return AuthenticationResponse.builder()
                .token(jwtToken)
                .build();
    }
}
