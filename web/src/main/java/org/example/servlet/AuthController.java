package org.example.servlet;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.security.AuthenticationRequest;
import org.example.security.AuthenticationResponse;
import org.example.security.RegisterRequest;
import org.example.service.AuthenticationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;


@RequestMapping("/login")
@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationService service;

    @PostMapping("/register")
    public ResponseEntity<AuthenticationResponse> register(
            @Valid @RequestBody RegisterRequest request
    ) {
        return ResponseEntity.ok(service.register(request));
    }

    @PostMapping("/auth")
    public ResponseEntity<AuthenticationResponse> authenticate(
           @Valid @RequestBody AuthenticationRequest request
    ) {
        return ResponseEntity.ok(service.authenticate(request));
    }
    
    @GetMapping("/oauth2")
    public ResponseEntity<String> home(@AuthenticationPrincipal OAuth2User user){
        return ResponseEntity.ok("hello endpoint"+user.getAttributes());
    }

}
