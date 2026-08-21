package com.restaurante.kitchen_api.service;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.restaurante.kitchen_api.dto.UsuarioDTO;
import com.restaurante.kitchen_api.model.Usuario;
import com.restaurante.kitchen_api.repository.UsuarioRepository;

import lombok.RequiredArgsConstructor;



@Service
@RequiredArgsConstructor
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    private final ModelMapper mapper;

    private final PasswordEncoder passwordEncoder;

    public List<UsuarioDTO> listarTodos(){
        
        List<Usuario> usuarios = usuarioRepository.findAll();

        return usuarios.stream()
        .map(usuario -> mapper.map(usuario, UsuarioDTO.class))
        .collect(Collectors.toList());
    }

    public UsuarioDTO listarUsuario(Integer id) {
    Usuario usuario = usuarioRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario nao existente"));

    return mapper.map(usuario, UsuarioDTO.class);
}

    public UsuarioDTO adicionarUsuario(UsuarioDTO usuarioDTO){

        Usuario usuario = mapper.map(usuarioDTO, Usuario.class);
        
        usuario.setPassword(passwordEncoder.encode(usuarioDTO.getPassword()));

        usuario = usuarioRepository.save(usuario);

        return mapper.map(usuario, UsuarioDTO.class);

    }

    public UsuarioDTO editarUsuario(UsuarioDTO usuarioDTO, Integer id){

        Usuario usuario = usuarioRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario nao existente"));
       
        usuarioDTO.setId(id);

        mapper.map(usuarioDTO, usuario);

        usuario = usuarioRepository.save(usuario);

        return mapper.map(usuario, UsuarioDTO.class);


    }


    public String tipoUser(Integer id) {
    Usuario usuario = usuarioRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario não existente"));

    return usuario.getPerfil().name();
}

    public String deletarUsuario(Integer id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario não existente"));
        usuarioRepository.delete(usuario);
        return "Usuario deletado com sucesso";
    }





}
