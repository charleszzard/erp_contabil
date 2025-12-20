package com.erpcontabil.api.service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.erpcontabil.api.entity.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {

    // Em produção, isso deve vir de uma variável de ambiente!
    @Value("${api.security.token.secret:minha-chave-secreta-super-dificil}")
    private String secret;

    public String gerarToken(User user) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            return JWT.create()
                    .withIssuer("erp-contabil-api") // Quem gerou
                    .withSubject(user.getEmail())   // Quem é o dono (Login)
                    .withClaim("id", user.getId().toString()) // Info extra útil
                    .withClaim("tenantId", user.getTenant().getId().toString())
                    .withExpiresAt(dataExpiracao()) // Validade
                    .sign(algorithm);
        } catch (JWTCreationException exception) {
            throw new RuntimeException("Erro ao gerar token JWT", exception);
        }
    }

    public String validarToken(String tokenJWT) {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            return JWT.require(algorithm)
                    .withIssuer("erp-contabil-api")
                    .build()
                    .verify(tokenJWT)
                    .getSubject(); // Retorna o email se estiver válido
        } catch (JWTVerificationException exception) {
            return ""; // Token inválido ou expirado
        }
    }

    private Instant dataExpiracao() {
        // Token expira em 2 horas (fuso de Brasília -3)
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-03:00"));
    }
}