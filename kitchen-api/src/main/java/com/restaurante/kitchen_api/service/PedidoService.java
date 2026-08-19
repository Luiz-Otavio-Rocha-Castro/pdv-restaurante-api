package com.restaurante.kitchen_api.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.restaurante.kitchen_api.dto.PedidoDTO;
import com.restaurante.kitchen_api.model.FormaDePag;
import com.restaurante.kitchen_api.model.Pedido;
import com.restaurante.kitchen_api.model.StatusPedido;
import com.restaurante.kitchen_api.repository.PedidoRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class PedidoService {
    private final PedidoRepository pedidoRepository;

    private final ModelMapper mapper;


    public List<PedidoDTO> listarTodos(){
        
        List<Pedido> pedidos = pedidoRepository.findAll();

        return pedidos.stream()
        .map(pedido -> mapper.map(pedido, PedidoDTO.class))
        .collect(Collectors.toList());
    }

    public PedidoDTO listarPedido(Integer id) {
        Pedido pedido = pedidoRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido nao existente"));

        return mapper.map(pedido, PedidoDTO.class);
    }   

    public List<PedidoDTO> listarPedidoStatus(StatusPedido status){
        return pedidoRepository.findByStatus(status).stream()
            .map(pedido -> mapper.map(pedido, PedidoDTO.class))
            .collect(Collectors.toList());
    }

     public PedidoDTO adicionarPedido(PedidoDTO pedidoDTO){

        verificaPagamento(pedidoDTO);

        Pedido pedido = mapper.map(pedidoDTO, Pedido.class);

        pedido.setHora(LocalDateTime.now());

        pedido = pedidoRepository.save(pedido);

        return mapper.map(pedido, PedidoDTO.class);

    }


    public PedidoDTO editarPedido(PedidoDTO pedidoDTO, Integer id){

        Pedido pedido = pedidoRepository.findById(id)
        .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido nao existente"));
       
        pedidoDTO.setId(id);

        verificaPagamento(pedidoDTO);

        mapper.map(pedidoDTO, pedido);

        pedido = pedidoRepository.save(pedido);

        return mapper.map(pedido, PedidoDTO.class);


    }
    

     public String deletarPedido(Integer id){
         Pedido pedido = pedidoRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido nao existente"));

        pedidoRepository.delete(pedido);
        return "Pedido deletada com sucesso";
    }


    private void verificaPagamento(PedidoDTO pedidoDTO){
        if(pedidoDTO.getStatus() == StatusPedido.PAGO){
            if(pedidoDTO.getPagamento() == null){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Precisa ser informado a forma de pagamento");
            }
            if(pedidoDTO.getPagamento() == FormaDePag.DINHEIRO){
                if(pedidoDTO.getValorPago() == null){
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Precisa ser informado o valor pago");
                }
                if(pedidoDTO.getValorPago().compareTo(pedidoDTO.getValorTotal()) < 0){
                    throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "O valor informado é menor que o valor total do pedido");
                }
                if(pedidoDTO.getValorPago().compareTo(pedidoDTO.getValorTotal()) > 0){
                   pedidoDTO.setTroco(pedidoDTO.getValorPago().subtract(pedidoDTO.getValorTotal()));
                }
                
            }
        }
    }

}
