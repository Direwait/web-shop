package org.example.service;

import lombok.RequiredArgsConstructor;
import org.example.DAO.Impl.ClientDAOImpl;
import org.example.jwt.JwtService;
import org.example.model.Client;
import org.example.role.Role;
import org.example.security.AuthenticationRequest;
import org.example.security.AuthenticationResponse;
import org.example.security.RegisterRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    @Autowired
    private final ClientDAOImpl clientDAO;
    @Autowired
    private final PasswordEncoder passwordEncoder;
    @Autowired
    private final JwtService jwtService;
    @Autowired
    private final AuthenticationManager authenticationManager;

    public AuthenticationResponse register(RegisterRequest request) {
    var client = Client.builder()
            .clientFirstName(request.getFirstName())
            .clientLastName(request.getLastName())
            .clientMail(request.getMail())
            .clientAddress(request.getAddress())
            .clientPassword(passwordEncoder.encode(request.getPassword()))
            .role(Role.USER)
            .build();
    clientDAO.save(client);
    var jwtToken = jwtService.generateToken(client);
    return AuthenticationResponse.builder()
            .token(jwtToken)
            .build();
    }

    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getMail(),
                        request.getPassword()
                )
        );
        var client = clientDAO.findByClientMail(request.getMail()).orElseThrow();
        var jwtToken = jwtService.generateToken(client);
        return AuthenticationResponse.builder()
                .token(jwtToken)
                .build();
    }
}
