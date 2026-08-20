package com.restaurante.kitchen_api.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.restaurante.kitchen_api.dto.ProdutoDTO;
import com.restaurante.kitchen_api.model.Produto;
import com.restaurante.kitchen_api.repository.ProdutoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final ModelMapper mapper;

    public List<ProdutoDTO> listarTodos() {
        List<Produto> produtos = produtoRepository.findAll();
        return produtos.stream()
                .map(produto -> mapper.map(produto, ProdutoDTO.class))
                .collect(Collectors.toList());
    }

    public ProdutoDTO listarProduto(Integer id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não existente"));
        return mapper.map(produto, ProdutoDTO.class);
    }

    public ProdutoDTO adicionarProduto(ProdutoDTO produtoDTO) {
        Produto produto = mapper.map(produtoDTO, Produto.class);
        produto = produtoRepository.save(produto);
        return mapper.map(produto, ProdutoDTO.class);
    }

    public ProdutoDTO editarProduto(ProdutoDTO produtoDTO, Integer id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não existente"));

        produtoDTO.setId(id);
        mapper.map(produtoDTO, produto);
        produto = produtoRepository.save(produto);
        return mapper.map(produto, ProdutoDTO.class);
    }

    public String deletarProduto(Integer id) {
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produto não existente"));
        produtoRepository.delete(produto);
        return "Produto deletado com sucesso";
    }

}
