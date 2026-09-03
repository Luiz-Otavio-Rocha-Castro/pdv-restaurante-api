package com.restaurante.kitchen_api.modules.pedido;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.restaurante.kitchen_api.modules.cliente.Cliente;
import com.restaurante.kitchen_api.modules.cliente.ClienteRepository;
import com.restaurante.kitchen_api.modules.mesa.MesaRepository;
import com.restaurante.kitchen_api.modules.pedido.dto.PedidoDtos.CancelRequest;
import com.restaurante.kitchen_api.modules.pedido.dto.PedidoDtos.CreateDeliveryRequest;
import com.restaurante.kitchen_api.modules.pedido.dto.PedidoDtos.CreatePresencialRequest;
import com.restaurante.kitchen_api.modules.pedido.dto.PedidoDtos.Response;
import com.restaurante.kitchen_api.modules.pedido.dto.PedidoDtos.StatusPedidoRequest;
import com.restaurante.kitchen_api.modules.pedido.dto.PedidoDtos.UpdateRequest;
import com.restaurante.kitchen_api.modules.pedido.enums.StatusPedido;
import com.restaurante.kitchen_api.modules.pedido.enums.TipoPedido;
import com.restaurante.kitchen_api.modules.pedido.item.ItemPedido;
import com.restaurante.kitchen_api.modules.pedido.item.ItemPedidoRepository;
import com.restaurante.kitchen_api.modules.pedido.pagamento.PagamentoRepository;
import com.restaurante.kitchen_api.modules.usuario.UsuarioRepository;
import com.restaurante.kitchen_api.shared.globalexception.RegraNegocioException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final MesaRepository mesaRepository;
    private final UsuarioRepository usuarioRepository;
    private final ClienteRepository clienteRepository;
    private final PagamentoRepository pagamentoRepository;
    private final ItemPedidoRepository itemPedidoRepository;

    public Page<Response> listarTodos(Pageable pageable) {
        return pedidoRepository.findAll(pageable).map(Response::from);
    }

    public Response listarPedido(Long id) {
        return pedidoRepository.findById(id)
                .map(Response::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido nao existente"));
    }

    public List<Response> listarPedidoStatus(StatusPedido status) {
        return pedidoRepository.findByStatus(status).stream()
                .map(Response::from)
                .toList();
    }

    @Transactional
    public Response criarPedidoPresencial(CreatePresencialRequest request) {
        Cliente cliente = resolverCliente(request.nomeCliente(), request.telefoneCliente());

        Pedido pedido = new Pedido();
        pedido.setMesa(mesaRepository.getReferenceById(request.idMesa()));
        pedido.setUsuario(usuarioRepository.getReferenceById(request.idUsuario()));
        pedido.setCliente(cliente);
        pedido.setTipoPedido(TipoPedido.SALAO);
        pedido.setStatus(StatusPedido.PENDENTE);
        pedido.setQuantidadePessoas(request.quantidadePessoas());
        pedido.setValorTotal(BigDecimal.ZERO);
        pedido.setTaxaServico(request.taxaServico());
        pedido.setDesconto(request.desconto());

        return Response.from(pedidoRepository.save(pedido));
    }

    @Transactional
    public Response criarPedidoDelivery(CreateDeliveryRequest request) {
        Pedido pedido = new Pedido();
        pedido.setCliente(clienteRepository.getReferenceById(request.idCliente()));
        pedido.setTipoPedido(TipoPedido.DELIVERY);
        pedido.setStatus(StatusPedido.PENDENTE);
        pedido.setQuantidadePessoas(request.quantidadePessoas());
        pedido.setValorTotal(BigDecimal.ZERO);
        pedido.setTaxaEntrega(request.taxaEntrega());
        pedido.setDesconto(request.desconto());
        pedido.setEnderecoEntrega(request.enderecoEntrega());
        pedido.setBairroEntrega(request.bairroEntrega());
        pedido.setReferenciaEntrega(request.referenciaEntrega());

        return Response.from(pedidoRepository.save(pedido));
    }

    private Cliente resolverCliente(String nome, String telefone) {
        if (telefone != null && !telefone.isBlank()) {
            Optional<Cliente> existente = clienteRepository.findByTelefone(telefone);
            if (existente.isPresent()) {
                return existente.get();
            }
        }

        if (nome != null && !nome.isBlank()) {
            Cliente novoCliente = Cliente.builder()
                    .nome(nome)
                    .telefone(telefone)
                    .build();
            return clienteRepository.save(novoCliente);
        }

        return null;
    }

    @Transactional
    public Response editarPedido(UpdateRequest request, Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido nao existente"));

        if (request.quantidadePessoas() != null) pedido.setQuantidadePessoas(request.quantidadePessoas());
        if (request.taxaServico() != null) pedido.setTaxaServico(request.taxaServico());
        if (request.taxaEntrega() != null) pedido.setTaxaEntrega(request.taxaEntrega());
        if (request.desconto() != null) pedido.setDesconto(request.desconto());
        if (request.enderecoEntrega() != null) pedido.setEnderecoEntrega(request.enderecoEntrega());
        if (request.bairroEntrega() != null) pedido.setBairroEntrega(request.bairroEntrega());
        if (request.referenciaEntrega() != null) pedido.setReferenciaEntrega(request.referenciaEntrega());
        if (request.idMesa() != null) pedido.setMesa(mesaRepository.getReferenceById(request.idMesa()));
        if (request.idUsuario() != null) pedido.setUsuario(usuarioRepository.getReferenceById(request.idUsuario()));
        if (request.idCliente() != null) pedido.setCliente(clienteRepository.getReferenceById(request.idCliente()));

        recalcularValorTotal(pedido);

        return Response.from(pedidoRepository.save(pedido));
    }

    @Transactional
    public Response mudarStatus(StatusPedidoRequest request, Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido nao existente"));

        StatusPedido statusAtual = pedido.getStatus();
        StatusPedido novoStatus = request.status();

        if (!statusAtual.podeTransicionarPara(novoStatus)) {
            throw new RegraNegocioException(
                "Transicao de " + statusAtual + " para " + novoStatus + " nao e permitida",
                HttpStatus.BAD_REQUEST
            );
        }

        if (novoStatus == StatusPedido.CONCLUIDO && !pagamentoRepository.existsByPedidoId(id)) {
            throw new RegraNegocioException(
                "Pedido deve ter pelo menos um pagamento para ser concluido",
                HttpStatus.BAD_REQUEST
            );
        }

        pedido.setStatus(novoStatus);
        return Response.from(pedidoRepository.save(pedido));
    }

    @Transactional
    public Response cancelarPedido(CancelRequest request, Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido nao existente"));

        if (!pedido.getStatus().podeTransicionarPara(StatusPedido.CANCELADO)) {
            throw new RegraNegocioException(
                "Pedido com status " + pedido.getStatus() + " nao pode ser cancelado",
                HttpStatus.BAD_REQUEST
            );
        }

        pedido.setStatus(StatusPedido.CANCELADO);
        pedido.setMotivoCancelamento(request.motivoCancelamento());

        return Response.from(pedidoRepository.save(pedido));
    }

    @Transactional
    public void recalcularValorTotal(Pedido pedido) {
        List<ItemPedido> itens = itemPedidoRepository.findByPedidoId(pedido.getId());

        BigDecimal somaItens = itens.stream()
                .map(item -> item.getQuantidade().multiply(item.getProduto().getPreco()).setScale(2, RoundingMode.HALF_UP))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal taxaServico = pedido.getTaxaServico() != null ? pedido.getTaxaServico() : BigDecimal.ZERO;
        BigDecimal taxaEntrega = pedido.getTaxaEntrega() != null ? pedido.getTaxaEntrega() : BigDecimal.ZERO;
        BigDecimal desconto = pedido.getDesconto() != null ? pedido.getDesconto() : BigDecimal.ZERO;

        BigDecimal valorTotal = somaItens.add(taxaServico).add(taxaEntrega).subtract(desconto)
                .max(BigDecimal.ZERO);

        pedido.setValorTotal(valorTotal);
    }
}
