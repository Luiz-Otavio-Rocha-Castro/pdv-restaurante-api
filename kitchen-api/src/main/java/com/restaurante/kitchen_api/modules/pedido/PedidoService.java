package com.restaurante.kitchen_api.modules.pedido;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.restaurante.kitchen_api.modules.cliente.ClienteRepository;
import com.restaurante.kitchen_api.modules.mesa.MesaRepository;
import com.restaurante.kitchen_api.modules.pedido.dto.PedidoDtos.CancelRequest;
import com.restaurante.kitchen_api.modules.pedido.dto.PedidoDtos.CreateRequest;
import com.restaurante.kitchen_api.modules.pedido.dto.PedidoDtos.Response;
import com.restaurante.kitchen_api.modules.pedido.dto.PedidoDtos.UpdateRequest;
import com.restaurante.kitchen_api.modules.pedido.enums.StatusPedido;
import com.restaurante.kitchen_api.modules.pedido.enums.TipoPedido;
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

    public Response adicionarPedido(CreateRequest request) {
        validarRegrasCriacao(request);

        Pedido pedido = new Pedido();
        pedido.setMesa(request.idMesa() != null ? mesaRepository.getReferenceById(request.idMesa()) : null);
        pedido.setUsuario(usuarioRepository.getReferenceById(request.idUsuario()));
        pedido.setCliente(request.idCliente() != null ? clienteRepository.getReferenceById(request.idCliente()) : null);
        pedido.setTipoPedido(request.tipoPedido());
        pedido.setStatus(StatusPedido.PENDENTE);
        pedido.setQuantidadePessoas(request.quantidadePessoas());
        pedido.setValorTotal(BigDecimal.ZERO);
        pedido.setTaxaServico(request.taxaServico());
        pedido.setTaxaEntrega(request.taxaEntrega());
        pedido.setDesconto(request.desconto());
        pedido.setEnderecoEntrega(request.enderecoEntrega());
        pedido.setBairroEntrega(request.bairroEntrega());
        pedido.setReferenciaEntrega(request.referenciaEntrega());

        return Response.from(pedidoRepository.save(pedido));
    }

    private void validarRegrasCriacao(CreateRequest request) {
        if (request.tipoPedido() == TipoPedido.SALAO && request.idMesa() == null) {
            throw new RegraNegocioException( "Pedido SALAO requer uma mesa", HttpStatus.BAD_REQUEST);
        }
        if (request.tipoPedido() == TipoPedido.DELIVERY) {
            if (request.enderecoEntrega() == null || request.enderecoEntrega().isBlank()) {
                throw new RegraNegocioException("Pedido DELIVERY requer endereco de entrega", HttpStatus.BAD_REQUEST);
            }
            if (request.bairroEntrega() == null || request.bairroEntrega().isBlank()) {
                throw new RegraNegocioException("Pedido DELIVERY requer bairro de entrega", HttpStatus.BAD_REQUEST);
            }
            if (request.referenciaEntrega() == null || request.referenciaEntrega().isBlank()) {
                throw new RegraNegocioException("Pedido DELIVERY requer referencia de entrega", HttpStatus.BAD_REQUEST);
            }
        }
    }

    public Response editarPedido(UpdateRequest request, Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido nao existente"));

        if (request.tipoPedido() != null) pedido.setTipoPedido(request.tipoPedido());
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

        return Response.from(pedidoRepository.save(pedido));
    }

    public Response cancelarPedido(CancelRequest request, Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido nao existente"));

        pedido.setStatus(StatusPedido.CANCELADO);
        pedido.setMotivoCancelamento(request.motivoCancelamento());

        return Response.from(pedidoRepository.save(pedido));
    }
}
