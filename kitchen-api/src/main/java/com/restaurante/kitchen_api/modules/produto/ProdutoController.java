package com.restaurante.kitchen_api.modules.produto;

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

import com.restaurante.kitchen_api.modules.produto.dto.ProdutoDtos.Request;
import com.restaurante.kitchen_api.modules.produto.dto.ProdutoDtos.Response;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/produtos")
@RequiredArgsConstructor
public class ProdutoController {

    private final ProdutoService produtoService;

    @GetMapping
    public List<Response> listarTodos() {
        return produtoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Response listarProduto(@PathVariable Long id) {
        return produtoService.listarProduto(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Response adicionarProduto(@RequestBody Request request) {
        return produtoService.adicionarProduto(request);
    }

    @PutMapping("/{id}")
    public Response editarProduto(@RequestBody Request request, @PathVariable Long id) {
        return produtoService.editarProduto(request, id);
    }

    @DeleteMapping("/{id}")
    public String deletarProduto(@PathVariable Long id) {
        return produtoService.deletarProduto(id);
    }
}
