package com.peoplefirst.hrms.module.core.controller;


import com.peoplefirst.hrms.module.core.dto.AuthRequestDTO;
import com.peoplefirst.hrms.module.core.dto.AuthResponseDTO;
import com.peoplefirst.hrms.module.core.dto.TokenRefreshRequestDTO;
import com.peoplefirst.hrms.module.core.entity.RefreshToken;
import com.peoplefirst.hrms.module.core.entity.User;
import com.peoplefirst.hrms.module.core.repository.UserRepository;
import com.peoplefirst.hrms.module.core.security.CustomUserDetailsService;
import com.peoplefirst.hrms.module.core.security.JwtUtil;
import com.peoplefirst.hrms.module.core.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.CrossOrigin;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final CustomUserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;
    private final RefreshTokenService refreshTokenService;
    private final UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody AuthRequestDTO request) {
        // 1. Verify username and password (using AuthRequestDTO instead of LoginRequestDTO)
        System.out.println("DEBUG: Login attempt for: " + request.getUsername());
        try {
            // This is where the password check happens!
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
            );
        } catch (Exception e) {
            System.out.println("DEBUG: Auth Failed: " + e.getMessage());
            throw e; // This will return 401 Unauthorized to Angular
        }

        // 2. Generate the short-lived JWT Access Token
        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getUsername());
        String jwt = jwtUtil.generateToken(userDetails.getUsername());

        // 3. Generate the long-lived Refresh Token
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(user.getUserId());

        // 4. Return both! (using AuthResponseDTO)
        return ResponseEntity.ok(new AuthResponseDTO(jwt, refreshToken.getToken()));
    }

    @PostMapping("/refresh")
    public ResponseEntity<AuthResponseDTO> refreshToken(@RequestBody TokenRefreshRequestDTO request) {
        String requestRefreshToken = request.getRefreshToken();

        return refreshTokenService.findByToken(requestRefreshToken)
                .map(refreshTokenService::verifyExpiration)
                .map(RefreshToken::getUser)
                .map(user -> {
                    // Generate a brand new Access Token
                    UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());
                    String newAccessToken = jwtUtil.generateToken(userDetails.getUsername());
                    
                    // Return the new Access token, and give them back the same Refresh token
                    return ResponseEntity.ok(new AuthResponseDTO(newAccessToken, requestRefreshToken));
                })
                .orElseThrow(() -> new RuntimeException("Refresh token is not in database!"));
    }
}




    // // 1. REGISTER A NEW USER
    // @PostMapping("/register")
    // public ResponseEntity<?> register(@RequestBody AuthRequestDTO dto) {
    //     if (userRepository.findByUsername(dto.getUsername()).isPresent()) {
    //         return ResponseEntity.badRequest().body("Username already exists!");
    //     }

    //     // Fetch our default 'EMPLOYEE' role (ID 1 that we created in SQL earlier)
    //     Role employeeRole = roleRepository.findById(1L)
    //             .orElseThrow(() -> new RuntimeException("Default role not found. Please insert it into DB."));

    //     User newUser = new User();
    //     newUser.setUsername(dto.getUsername());
    //     // ENCRYPT THE PASSWORD!
    //     newUser.setPasswordHash(passwordEncoder.encode(dto.getPassword()));
    //     newUser.setRole(employeeRole);

    //     userRepository.save(newUser);
    //     return new ResponseEntity<>("User registered successfully!", HttpStatus.CREATED);
    // }

   