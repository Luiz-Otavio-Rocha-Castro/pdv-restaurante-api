package com.restaurante.kitchen_api.modules.pedido;

import java.util.List;

import com.restaurante.kitchen_api.modules.pedido.enums.StatusPedido;

import org.springframework.data.jpa.repository.JpaRepository;


public interface PedidoRepository extends JpaRepository<Pedido,Long>{
    List<Pedido> findByStatus(StatusPedido status);
}
