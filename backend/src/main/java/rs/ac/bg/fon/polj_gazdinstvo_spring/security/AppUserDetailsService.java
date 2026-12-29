package rs.ac.bg.fon.polj_gazdinstvo_spring.security;

import java.util.ArrayList;
import java.util.List;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import rs.ac.bg.fon.polj_gazdinstvo_spring.entity.impl.Administrator;
import rs.ac.bg.fon.polj_gazdinstvo_spring.repository.impl.AdministratorRepository;

@Service
public class AppUserDetailsService implements UserDetailsService{
     private final AdministratorRepository admini;

    public AppUserDetailsService(AdministratorRepository admini) {
        this.admini = admini;
    }
     
    public UserDetails loadUserByUsername(String username){
        Administrator a=admini.findByUsername(username);
        if (a==null) throw new UsernameNotFoundException("Not found");

        List<GrantedAuthority> authorities = new ArrayList<>();
        authorities.add(new SimpleGrantedAuthority("ROLE_"+ a.getRole().name()));
        a.getRole().getPermissions()
                .forEach(p -> authorities.add(new SimpleGrantedAuthority(p.name())));

        return new User(
                a.getUsername(),
                a.getPasswordHash(),
                a.isEnabled(),
                true, //account non expired
                true, // credentials non expired
                true, // account non locked
                authorities
        );
    }
}
