package com.emplois_2af.emplois.infra.services;

import com.emplois_2af.emplois.application.dtos.UserDto;
import com.emplois_2af.emplois.domain.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Base64;
import java.util.Date;

@Service
public class JwtService {

    private static final String SECRET_KEY = "MaSuperCleSecreteTresLonguePourJWT12345678901234567890";

    private SecretKey getSigningKey() {
        byte[] keyBytes = Base64.getDecoder().decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    public String generateToken(User user) {
        long expirationTime = 1000 * 60 * 60; // 1 heures
        return Jwts.builder()
                .subject(user.getEmail())
                .claim("userType", user.getClass().getSimpleName())
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis() + expirationTime))
                .signWith(getSigningKey()) // Signature avec la clé secrète
                .compact(); // Génère le token
    }

    public Claims extractClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey()) // Méthode de vérification des tokens
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public boolean isTokenValid(String token) {
        try {
            Jwts.parser()
                    .verifyWith(getSigningKey()) // Vérifie la signature
                    .build()
                    .parseSignedClaims(token) // Analyse les claims du token
                    .getPayload(); // Récupère le contenu

            return true; // Si aucune exception, le token est valide
        } catch (JwtException | IllegalArgumentException e) {
            return false; // Si une erreur est levée, le token est invalide
        }
    }

    public boolean isTokenExpired(String token) {
        try {
            Date expirationDate = Jwts.parser()
                    .verifyWith(getSigningKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .getExpiration();

            return expirationDate.before(new Date()); // Retourne true si le token est expiré
        } catch (JwtException | IllegalArgumentException e) {
            return true; // Si une exception est levée, on considère le token comme expiré
        }
    }

}
