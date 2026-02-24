package med.voll.api.domain.user;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

// @Service é um componente do tipo serviço, e carrega quando inicializar o projeto
// UserDetailsService é do próprio spring representa o serviço de autenticação do usuario
// não é necessário add essa classe a nenhuma controller, desde que utilize da anotação @Service e implements UserDetailsService
@Service
public class AuthenticationService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername( String username ) throws UsernameNotFoundException {
        return userRepository.findByLogin(username);
    }
}
