package br.com.bpmachado.instituicao.financeira.config;

import jakarta.annotation.PostConstruct;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import java.security.Key;
import java.util.Date;

@Component
public class JwtTokenGenerator {

    public static String TOKEN_FIXO;
    private static final String SECRET_KEY = "bpmachado-chave-jwt-fixa-para-autenticacao-256bits";

    @PostConstruct
    public void gerarTokenFixo() {
        Key key = Keys.hmacShaKeyFor(SECRET_KEY.getBytes());

        Date expiracaoFixa = new Date(4000000000000L); // ano 2096

        String token = Jwts.builder()
                .setSubject("usuario-fixo")
                .claim("role", "admin")
                .setExpiration(expiracaoFixa)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();

        TOKEN_FIXO = "Bearer " + token;

        System.out.println("🔐 TOKEN_FIXO gerado:");
        System.out.println(TOKEN_FIXO);
    }

    public static String getSecretKey() {
        return SECRET_KEY;
    }
}