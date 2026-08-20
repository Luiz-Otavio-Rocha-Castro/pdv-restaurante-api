package com.restaurante.kitchen_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restaurante.kitchen_api.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Integer> {

}
