package dev.pridankish.studybuddyapigateway.service;

import dev.pridankish.studybuddyapigateway.entity.Role;
import dev.pridankish.studybuddyapigateway.entity.User;
import dev.pridankish.studybuddyapigateway.repository.UserDetailsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserDetailsRepository userDetailsRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userDetailsRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Username not found!"));
    }

    public User registerUser(String username, String password, String group) {
        User userToSave = User.builder()
                .username(username)
                .password(passwordEncoder.encode(password))
                .group(group)
                .role(Role.USER)
                .build();

        return userDetailsRepository.save(userToSave);
    }
}
