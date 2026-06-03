package com.store.auth;

import com.store.auth.dto.*;
import com.store.security.JwtService;
import com.store.user.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {
    
    private final UserRepository repo;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;
    private final RefreshTokenRepository refreshTokenRepository;
    @Value("${jwt.refresh.expiration}")
    private Long refreshTokenDurationMs;
    
    public AuthResponse register(RegisterRequest req) {
        
        if (repo.existsByEmail(req.getEmail())) {
            return new AuthResponse("","", "Email already exists");
        }
        
        User user = User.builder()
                .firstName(req.getFirstName())
                .lastName(req.getLastName())
                .email(req.getEmail())
                .passwordHash(encoder.encode(req.getPassword()))
                .role(Role.CUSTOMER)
                .enabled(true)
                .createdAt(LocalDateTime.now())
                .build();
        
        repo.save(user);
        
        String token = jwtService.generateToken(user.getEmail());
        RefreshToken refreshToken = createRefreshToken(user);
        return new AuthResponse(token, refreshToken.getToken(),"User registered successfully");
    }
    
    public AuthResponse login(LoginRequest req) {
        
        User user = repo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
        
        if (!encoder.matches(req.getPassword(), user.getPasswordHash())) {
            throw new RuntimeException("Invalid credentials");
        }
        
        String token = jwtService.generateToken(user.getEmail());
        RefreshToken refreshToken = createRefreshToken(user);
        
        return new AuthResponse(token, refreshToken.getToken(), "Login successful");
    }
    
    public RefreshToken createRefreshToken(User user) {
        
        RefreshToken refreshToken = new RefreshToken();
        
        refreshToken.setUser(user);
        refreshToken.setToken(UUID.randomUUID().toString());
        
        refreshToken.setExpiryDate(
                Instant.now()
                        .plusMillis(refreshTokenDurationMs)
        );
        
        return refreshTokenRepository.save(refreshToken);
    }
    
    public RefreshToken verifyExpiration(
            RefreshToken token) {
        
        if (token.getExpiryDate()
                .isBefore(Instant.now())) {
            
            refreshTokenRepository.delete(token);
            
            throw new RuntimeException(
                    "Refresh token expired");
        }
        return token;
    }
    
    public Optional<RefreshToken> findByToken(
            String token) {
        
        return refreshTokenRepository.findByToken(token);
    }
    
    public AuthResponse refreshToken(
            RefreshTokenRequest request) {
        
        RefreshToken refreshToken =
                findByToken(request.refreshToken())
                        .orElseThrow(() -> new RuntimeException("Refresh token not found"));
        
        refreshToken =  verifyExpiration(refreshToken);
        
        User user = refreshToken.getUser();
        
        String accessToken =
                jwtService.generateToken(user.getEmail());
        return new AuthResponse(accessToken, refreshToken.getToken(), "");
    }
    
    public void logout(String refreshToken) {
        refreshTokenRepository.deleteByToken(
                refreshToken);
    }
}