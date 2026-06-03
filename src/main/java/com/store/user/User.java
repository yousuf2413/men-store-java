package com.store.user;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor @Builder
public class User {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    
    private String firstName;
    private String lastName;
    
    @Column(unique = true)
    private String email;
    
    private String passwordHash;
    
    @Enumerated(EnumType.STRING)
    private Role role;
    
    private Boolean enabled;
    
    private LocalDateTime createdAt;
}