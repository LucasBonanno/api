package med.voll.api.infra.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import med.voll.api.domain.user.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {
    @Value( "${api.security.toke.secret}" )
    private String secret;

    public String token( User user ) {
        try {
            Algorithm algorithm = Algorithm.HMAC256( secret );
            return JWT.create()
                    .withIssuer( "API Voll.med" )
                    .withSubject( user.getLogin() )
                    .withExpiresAt( dateExpired() )
                    .sign( algorithm );
        } catch( JWTCreationException exception ) {
            throw new RuntimeException( "erro ao gerar token jwt: ", exception );
        }
    }

    // método que valida o token
    public String getSubject(String token){
        try {
            Algorithm algorithm = Algorithm.HMAC256( secret );
            return JWT.require(algorithm)
                    .withIssuer( "API Voll.med" )
                    .build()
                    .verify( token )
                    .getSubject();
        } catch ( JWTVerificationException exception){
            throw new RuntimeException("JWT Token expired or invalid");
        }
    }

    private Instant dateExpired() {
        return LocalDateTime.now().plusHours( 2 ).toInstant( ZoneOffset.of( "-03:00" ) );
    }

}
