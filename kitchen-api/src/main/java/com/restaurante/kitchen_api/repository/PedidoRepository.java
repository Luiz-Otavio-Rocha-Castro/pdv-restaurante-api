package com.restaurante.kitchen_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restaurante.kitchen_api.model.Pedido;
import com.restaurante.kitchen_api.model.StatusPedido;

public interface PedidoRepository extends JpaRepository<Pedido,Integer>{
    List<Pedido> findByStatus(StatusPedido status);
}
