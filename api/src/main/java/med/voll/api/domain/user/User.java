package med.voll.api.domain.user;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Table( name = "users" )
@Entity( name = "User" )
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode( of = "id" )
public class User implements UserDetails {

    // UserDetails indica para o Spring que esta é a entidade de acesso do user
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY )
    private Long id;
    private String login;
    private String password;

    @Override
    // aqui é se no projeto tiver controle de perfil (admin, moderador, consultor....)
    public Collection< ? extends GrantedAuthority > getAuthorities() {
        // no caso deste projeto não tem controle de perfil então temos só uma simulação
        return List.of(new SimpleGrantedAuthority( "ROLE_USER" ) );
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return login;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
