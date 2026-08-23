package com.restaurante.kitchen_api.modules.pedido;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.restaurante.kitchen_api.modules.cliente.ClienteRepository;
import com.restaurante.kitchen_api.modules.mesa.MesaRepository;
import com.restaurante.kitchen_api.modules.pedido.dto.PedidoDtos.Request;
import com.restaurante.kitchen_api.modules.pedido.dto.PedidoDtos.Response;
import com.restaurante.kitchen_api.modules.pedido.enums.StatusPedido;
import com.restaurante.kitchen_api.modules.usuario.UsuarioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final MesaRepository mesaRepository;
    private final UsuarioRepository usuarioRepository;
    private final ClienteRepository clienteRepository;

    public List<Response> listarTodos() {
        return pedidoRepository.findAll().stream()
                .map(Response::from)
                .toList();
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

    public Response adicionarPedido(Request request) {
        Pedido pedido = new Pedido();
        pedido.setMesa(request.idMesa() != null ? mesaRepository.getReferenceById(request.idMesa()) : null);
        pedido.setUsuario(request.idUsuario() != null ? usuarioRepository.getReferenceById(request.idUsuario()) : null);
        pedido.setCliente(request.idCliente() != null ? clienteRepository.getReferenceById(request.idCliente()) : null);
        pedido.setTipoPedido(request.tipoPedido());
        pedido.setStatus(request.status());
        pedido.setMotivoCancelamento(request.motivoCancelamento());
        pedido.setQuantidadePessoas(request.quantidadePessoas());
        pedido.setValorTotal(request.valorTotal());
        pedido.setTaxaServico(request.taxaServico());
        pedido.setTaxaEntrega(request.taxaEntrega());
        pedido.setDesconto(request.desconto());
        pedido.setEnderecoEntrega(request.enderecoEntrega());
        pedido.setBairroEntrega(request.bairroEntrega());
        pedido.setReferenciaEntrega(request.referenciaEntrega());

        return Response.from(pedidoRepository.save(pedido));
    }

    public Response editarPedido(Request request, Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido nao existente"));

        if (request.valorTotal() != null) pedido.setValorTotal(request.valorTotal());
        if (request.status() != null) pedido.setStatus(request.status());
        if (request.tipoPedido() != null) pedido.setTipoPedido(request.tipoPedido());
        if (request.motivoCancelamento() != null) pedido.setMotivoCancelamento(request.motivoCancelamento());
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

    public String deletarPedido(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido nao existente"));
        pedidoRepository.delete(pedido);
        return "Pedido deletada com sucesso";
    }
}
