package com.restaurante.kitchen_api.modules.auth;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.restaurante.kitchen_api.modules.usuario.UsuarioRepository;
import com.restaurante.kitchen_api.shared.security.UserDetailsImpl;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthorizationService implements UserDetailsService{

    private final UsuarioRepository repository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
    return repository.findByLogin(username)
            .map(usuario -> new UserDetailsImpl(usuario))
            .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + username));
}
}
