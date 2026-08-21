package com.restaurante.kitchen_api.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.restaurante.kitchen_api.dto.UsuarioDTO;
import com.restaurante.kitchen_api.dto.request.UsuarioRequest;
import com.restaurante.kitchen_api.dto.response.UsuarioResponse;
import com.restaurante.kitchen_api.service.UsuarioService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final ModelMapper mapper;

    @GetMapping
    public List<UsuarioResponse> listarTodos() {
        return usuarioService.listarTodos().stream()
                .map(dto -> mapper.map(dto, UsuarioResponse.class))
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public UsuarioResponse listarUsuario(@PathVariable Integer id) {
        return mapper.map(usuarioService.listarUsuario(id), UsuarioResponse.class);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UsuarioResponse adicionarUsuario(@RequestBody UsuarioRequest request) {
        UsuarioDTO dto = mapper.map(request, UsuarioDTO.class);
        return mapper.map(usuarioService.adicionarUsuario(dto), UsuarioResponse.class);
    }

    @PutMapping("/{id}")
    public UsuarioResponse editarUsuario(@RequestBody UsuarioRequest request, @PathVariable Integer id) {
        UsuarioDTO dto = mapper.map(request, UsuarioDTO.class);
        return mapper.map(usuarioService.editarUsuario(dto, id), UsuarioResponse.class);
    }

    @DeleteMapping("/{id}")
    public String deletarUsuario(@PathVariable Integer id) {
        return usuarioService.deletarUsuario(id);
    }

}
