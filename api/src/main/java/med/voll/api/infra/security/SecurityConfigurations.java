package med.voll.api.infra.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity // indica ao spring que essas configs são de segurança
public class SecurityConfigurations {

    @Autowired
    private SecurityFilter securityFilter;

    // @Bean -> indica a exposição do retorno do obj para o spring.
    //serve para exportar uma classe para o Spring, para ele carregar e realizar a injeção de dependencias da classe em outra classe
    @Bean
    // SecurityFilterChain é um obj spring que retorna authenticação e authorization
    public SecurityFilterChain securityFilterChain( HttpSecurity http ) throws Exception {
        //csrf ( Cross-site Request Forgery ) ->
        // é uma segurança desnecessário pois pelo token gerado já possui essa defesa
        return http.csrf( csrf -> csrf.disable() )
                // sessionManagement -> gerenciamento da sessão
                // sessionCreationPolicy -> politica da sessão
                // basicamente aqui desabilita o formulário da applicação e passa a ser modo Stateless
                .sessionManagement( sm -> sm.sessionCreationPolicy( SessionCreationPolicy.STATELESS ) )
                // configuração de authorize que neste caso desbloqueia login
                .authorizeHttpRequests( req -> {
                    req.requestMatchers( HttpMethod.POST, "/login" ).permitAll(); // aqui permite em login
                    req.requestMatchers( "/v3/api-docs/**", "/swagger-ui.html", "/swagger-ui/**" ).permitAll(); // liberar api doc
                    req.anyRequest().authenticated(); // aqui configurado para as outras request devem ter autenticação
                } )
                // configuração para indicar ao spring que o filtro da aplicação deve vir antes do filtro do próprio spring
                .addFilterBefore( securityFilter, UsernamePasswordAuthenticationFilter.class )
                .build();
    }

    // AuthenticationManager sabe criar um authenticationManager
    // método que "ensina" ao spring que ele injeta o obj de authentication
    @Bean
    public AuthenticationManager authenticationManager( AuthenticationConfiguration configuration ) throws Exception {
        return configuration.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
