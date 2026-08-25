package com.restaurante.kitchen_api.modules.usuario;

import java.util.List;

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

import com.restaurante.kitchen_api.modules.usuario.dto.UsuarioDtos.Request;
import com.restaurante.kitchen_api.modules.usuario.dto.UsuarioDtos.Response;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    // private final UsuarioService usuarioService;

    // @GetMapping
    // public List<Response> listarTodos() {
    //     return usuarioService.listarTodos();
    // }

    // @GetMapping("/{id}")
    // public Response listarUsuario(@PathVariable Long id) {
    //     return usuarioService.listarUsuario(id);
    // }

    // @PostMapping
    // @ResponseStatus(HttpStatus.CREATED)
    // public Response adicionarUsuario(@RequestBody Request request) {
    //     return usuarioService.adicionarUsuario(request);
    // }

    // @PutMapping("/{id}")
    // public Response editarUsuario(@RequestBody Request request, @PathVariable Long id) {
    //     return usuarioService.editarUsuario(request, id);
    // }

    // @DeleteMapping("/{id}")
    // public String deletarUsuario(@PathVariable Long id) {
    //     return usuarioService.deletarUsuario(id);
    // }
}
