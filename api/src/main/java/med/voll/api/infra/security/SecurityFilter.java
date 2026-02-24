package med.voll.api.infra.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import med.voll.api.domain.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component // é utilizado para um o Spring carregar uma classe generica
//OncePerRequestFilter -> é um filtro que será usado peli spring que vai executar uma única vez para cada request
public class SecurityFilter extends OncePerRequestFilter {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UserRepository userRepository;

    @Override
    // FilterChain representa a cadeia de filtros da aplicação
    protected void doFilterInternal( HttpServletRequest request, HttpServletResponse response, FilterChain filterChain ) throws ServletException, IOException {
        var token = getToken( request );

        // config para indicar ao spring que o user está logado
        if( token != null ) {
            var subject = tokenService.getSubject( token ); // pega o token do cabeçalho e valida se está correto
            var user = userRepository.findByLogin( subject ); // carrega o usuario do banco
            var authentication = new UsernamePasswordAuthenticationToken( user, null, user.getAuthorities() ); // cria o dto que representa o user
            SecurityContextHolder.getContext().setAuthentication( authentication ); // envia autenticação indicando user logado
        }

        filterChain.doFilter( request, response ); // necessário para chamar os próximos filtros na aplicação
    }

    private String getToken( HttpServletRequest request ) {
        var authorizationHeader = request.getHeader( "Authorization" );
        if( authorizationHeader != null ) {
            return authorizationHeader.replace( "Bearer ", "" );
        }
        return null;
    }
}
