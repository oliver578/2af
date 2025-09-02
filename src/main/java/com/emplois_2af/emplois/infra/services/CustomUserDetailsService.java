package com.emplois_2af.emplois.infra.services;

import com.emplois_2af.emplois.domain.User;
import com.emplois_2af.emplois.infra.repositories.IUserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private IUserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Rechercher l'utilisateur par email (ou par nom d'utilisateur)
        User user = userRepository.findByEmail(username).orElseThrow();
        if (user == null) {
            throw new UsernameNotFoundException("Utilisateur non trouvé avec l'email: " + username);
        }
        // Convertir l'utilisateur en UserDetails (par exemple, avec un UserBuilder)
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                List.of()
        );
    }
}
