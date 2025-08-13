package com.SpringBootJWTAuth.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.SpringBootJWTAuth.Configure.JWTUtil;
import com.SpringBootJWTAuth.Entity.User;
import com.SpringBootJWTAuth.Repository.UserRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class AuthService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JWTUtil jwtUtil;

    @Autowired
    @Lazy
    private AuthenticationManager authenticationManager;

    public ResponseEntity<String> register(User user) {
        if(userRepository.existsByUsername(user.getUsername())){
            log.error("Username is already taken!");
            return ResponseEntity.badRequest().body("Username is already taken!");
        }else{
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            userRepository.save(user);
            return ResponseEntity.ok("User registered successfully!");
        }
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
        .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
        return new org.springframework.security.core.userdetails.User(user.getUsername(), user.getPassword(),
         List.of(new SimpleGrantedAuthority("ROLE_"+user.getRole())));
    }

    public ResponseEntity<String> login(User user) {
        try{
            
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
            UserDetails usd = loadUserByUsername(user.getUsername());

            String token = jwtUtil.generateTokens(usd.getUsername(), usd.getAuthorities());
            log.info("User logged in successfully! "+ user.getUsername());
            return ResponseEntity.ok("User logged in successfully!: "+ token);
        
        }catch(UsernameNotFoundException unEx){
            log.error("Invalid Username: "+user.getUsername());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid ");
        }catch(BadCredentialsException e){
            log.error("Invalid Crednetials: "+user.getUsername()+ " & "+user.getPassword());
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password");
        }catch(Exception e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred");
        }
    }
    

}
