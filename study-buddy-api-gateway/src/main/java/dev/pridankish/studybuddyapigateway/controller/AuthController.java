package dev.pridankish.studybuddyapigateway.controller;

import dev.pridankish.studybuddyapigateway.controller.dto.AuthRequestDto;
import dev.pridankish.studybuddyapigateway.controller.dto.RegistrationRequestDto;
import dev.pridankish.studybuddyapigateway.entity.User;
import dev.pridankish.studybuddyapigateway.service.CustomUserDetailsService;
import dev.pridankish.studybuddyapigateway.utils.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService customUserDetailsService;

    @PostMapping("/authenticate")
    public String generateToken(@RequestBody AuthRequestDto authRequestDto) {

        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(authRequestDto.username(), authRequestDto.password())
            );

            return jwtUtil.generateJwtToken(authRequestDto.username());

        } catch (Exception e) {
            return e.getMessage();
        }
    }


    @PostMapping("/register")
    public ResponseEntity<User> registerUser(@RequestBody RegistrationRequestDto registrationRequestDto) {
        User registeredUser = customUserDetailsService.registerUser(
                registrationRequestDto.username(),
                registrationRequestDto.password(),
                registrationRequestDto.group());

        return ResponseEntity.ok(registeredUser);
    }
}
