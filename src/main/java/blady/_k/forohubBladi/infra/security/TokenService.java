package blady._k.forohubBladi.infra.security;

import blady._k.forohubBladi.domain.usuario.Usuario;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Date;

@Service
public class TokenService {

    @Value("${api.security.secret}")
    private String apiSecret;

    public String generarToken(Usuario usuario) {
        SecretKey key = Keys.hmacShaKeyFor(apiSecret.getBytes());
        return Jwts.builder()
                .setIssuer("forohub")
                .setSubject(usuario.getEmail())
                .claim("id", usuario.getId())
                .setExpiration(generarFechaExpiracion())
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    public String getSubject(String token) {
        if (token == null) {
            throw new RuntimeException();
        }
        SecretKey key = Keys.hmacShaKeyFor(apiSecret.getBytes());
        return Jwts.parserBuilder()
                .setSigningKey(key)
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    private Date generarFechaExpiracion() {
        return Date.from(LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-05:00")));
    }

}
