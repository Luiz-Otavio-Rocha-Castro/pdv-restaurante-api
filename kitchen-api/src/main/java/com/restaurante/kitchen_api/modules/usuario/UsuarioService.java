package com.restaurante.kitchen_api.modules.usuario;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.restaurante.kitchen_api.modules.usuario.dto.UsuarioDtos.Request;
import com.restaurante.kitchen_api.modules.usuario.dto.UsuarioDtos.Response;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public List<Response> listarTodos() {
        return usuarioRepository.findAll().stream()
                .map(Response::from)
                .toList();
    }

    public Response listarUsuario(Long id) {
        return usuarioRepository.findById(id)
                .map(Response::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario nao existente"));
    }

    public Response adicionarUsuario(Request request) {
        Usuario usuario = new Usuario();
        usuario.setLogin(request.login());
        usuario.setNome(request.nome());
        usuario.setPerfil(request.perfil());
        if (request.password() != null) {
            usuario.setPassword(passwordEncoder.encode(request.password()));
        }
        return Response.from(usuarioRepository.save(usuario));
    }

    public Response editarUsuario(Request request, Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario nao existente"));

        if (request.login() != null) usuario.setLogin(request.login());
        if (request.nome() != null) usuario.setNome(request.nome());
        if (request.perfil() != null) usuario.setPerfil(request.perfil());
        if (request.password() != null) usuario.setPassword(passwordEncoder.encode(request.password()));

        return Response.from(usuarioRepository.save(usuario));
    }

    public String tipoUser(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario não existente"));
        return usuario.getPerfil().name();
    }

    public String deletarUsuario(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario não existente"));
        usuarioRepository.delete(usuario);
        return "Usuario deletado com sucesso";
    }
}
