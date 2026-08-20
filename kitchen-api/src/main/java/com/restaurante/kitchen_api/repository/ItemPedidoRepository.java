package com.restaurante.kitchen_api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.restaurante.kitchen_api.model.ItemPedido;
import com.restaurante.kitchen_api.model.StatusItemPedido;

public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Integer> {

    List<ItemPedido> findByPedidoId(Integer idPedido);

    List<ItemPedido> findByStatus(StatusItemPedido status);

}
