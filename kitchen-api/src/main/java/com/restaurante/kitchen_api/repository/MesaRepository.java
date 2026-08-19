package com.restaurante.kitchen_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restaurante.kitchen_api.model.Mesa;

public interface MesaRepository extends JpaRepository<Mesa, Integer> {

}
