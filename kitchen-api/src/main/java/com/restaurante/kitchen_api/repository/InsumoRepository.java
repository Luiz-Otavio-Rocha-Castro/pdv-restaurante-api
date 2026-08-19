package com.restaurante.kitchen_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restaurante.kitchen_api.model.Insumo;

public interface InsumoRepository extends JpaRepository<Insumo, Integer> {

}
