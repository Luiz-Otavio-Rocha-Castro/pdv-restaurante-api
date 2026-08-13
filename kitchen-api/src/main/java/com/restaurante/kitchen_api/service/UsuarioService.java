package com.restaurante.kitchen_api.service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.restaurante.kitchen_api.dto.UsuarioDTO;
import com.restaurante.kitchen_api.model.Usuario;
import com.restaurante.kitchen_api.repository.UsuarioRepository;

@Service
public class UsuarioService {

    UsuarioRepository usuarioRepository;

    ModelMapper mapper = new ModelMapper();

    public List<UsuarioDTO> listarTodos(){
        
        List<Usuario> usuarios = usuarioRepository.findAll();

        return usuarios.stream()
        .map(usuario -> mapper.map(usuario, UsuarioDTO.class))
        .collect(Collectors.toList());
    }

    public UsuarioDTO listarUsuario(Integer id){

        Optional<Usuario> user = usuarioRepository.findById(id);
        UsuarioDTO usuarioDTO = mapper.map(user.get(), UsuarioDTO.class);
        return usuarioDTO;

    }

    public UsuarioDTO adicionarUsuario(UsuarioDTO usuarioDTO){

        Usuario usuario = mapper.map(usuarioDTO, Usuario.class);
        
        usuario = usuarioRepository.save(usuario);

        return mapper.map(usuario, UsuarioDTO.class);

    }


}
