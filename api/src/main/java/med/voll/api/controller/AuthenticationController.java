package med.voll.api.controller;

import jakarta.validation.Valid;
import med.voll.api.domain.user.AuthenticationDTO;
import med.voll.api.domain.user.User;
import med.voll.api.infra.security.TokenJWTDto;
import med.voll.api.infra.security.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping( "/login" )
public class AuthenticationController {
    @Autowired
    private AuthenticationManager manager; // olhar a explicação na classe SecurityConfigurations

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public ResponseEntity login( @RequestBody @Valid AuthenticationDTO authenticationDto ) {
        var authenticationToken = new UsernamePasswordAuthenticationToken( authenticationDto.login(), authenticationDto.password() );
        var authenticate = manager.authenticate( authenticationToken ); // é aqui que o spring encontra a classe AuthenticationService
        String token = tokenService.token( ( User ) authenticate.getPrincipal() );
        return ResponseEntity.ok( new TokenJWTDto( token ) );
    }

}
