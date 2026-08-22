package com.restaurante.kitchen_api.modules.produto;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.restaurante.kitchen_api.modules.produto.dto.ProdutoDtos.Request;
import com.restaurante.kitchen_api.modules.produto.dto.ProdutoDtos.Response;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public List<Response> listarTodos() {
        return produtoRepository.findAll().stream()
                .map(Response::from)
                .toList();
    }

    public Response listarProduto(Long id) {
        return produtoRepository.findById(id)
                .map(Response::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não existente"));
    }

    public Response adicionarProduto(Request request) {
        Produto produto = new Produto();
        produto.setNome(request.nome());
        produto.setCusto(request.custo());
        produto.setCategoria(request.categoria());
        produto.setIdEmpresa(request.idEmpresa());
        return Response.from(produtoRepository.save(produto));
    }

    public Response editarProduto(Request request, Long id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não existente"));

        if (request.nome() != null) produto.setNome(request.nome());
        if (request.custo() != null) produto.setCusto(request.custo());
        if (request.categoria() != null) produto.setCategoria(request.categoria());
        if (request.idEmpresa() != null) produto.setIdEmpresa(request.idEmpresa());

        return Response.from(produtoRepository.save(produto));
    }

    public String deletarProduto(Long id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não existente"));
        produtoRepository.delete(produto);
        return "Produto deletado com sucesso";
    }
}
