package com.example.it211ss20b2.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TokenSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String refreshTokenValue;

    private boolean isRevoked;

    private boolean isExpired;

    @ManyToOne
    private Account account;
}