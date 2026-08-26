package com.restaurante.kitchen_api.modules.pedido.pagamento;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PagamentoRepository extends JpaRepository<Pagamento, Long> {
    boolean existsByPedidoId(Long idPedido);
}
