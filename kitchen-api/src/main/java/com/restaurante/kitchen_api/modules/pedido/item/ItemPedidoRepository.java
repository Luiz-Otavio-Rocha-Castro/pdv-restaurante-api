package com.restaurante.kitchen_api.modules.pedido.item;

import java.util.List;

import com.restaurante.kitchen_api.modules.pedido.item.enums.StatusItemPedido;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Long> {

    List<ItemPedido> findByPedidoId(Long idPedido);

    List<ItemPedido> findByStatus(StatusItemPedido status);

}
