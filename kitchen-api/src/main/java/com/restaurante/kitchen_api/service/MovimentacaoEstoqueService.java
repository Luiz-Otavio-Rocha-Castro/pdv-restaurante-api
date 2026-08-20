package com.restaurante.kitchen_api.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.restaurante.kitchen_api.dto.MovimentacaoEstoqueDTO;
import com.restaurante.kitchen_api.model.MovimentacaoEstoque;
import com.restaurante.kitchen_api.repository.MovimentacaoEstoqueRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MovimentacaoEstoqueService {

    private final MovimentacaoEstoqueRepository movimentacaoRepository;
    private final ModelMapper mapper;

    public List<MovimentacaoEstoqueDTO> listarTodas() {
        List<MovimentacaoEstoque> movimentacoes = movimentacaoRepository.findAll();
        return movimentacoes.stream()
                .map(mov -> mapper.map(mov, MovimentacaoEstoqueDTO.class))
                .collect(Collectors.toList());
    }

    public MovimentacaoEstoqueDTO listarMovimentacao(Integer id) {
        MovimentacaoEstoque mov = movimentacaoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Movimentação não existente"));
        return mapper.map(mov, MovimentacaoEstoqueDTO.class);
    }

    public List<MovimentacaoEstoqueDTO> listarPorInsumo(Integer idInsumo) {
        List<MovimentacaoEstoque> movimentacoes = movimentacaoRepository.findByInsumoId(idInsumo);
        return movimentacoes.stream()
                .map(mov -> mapper.map(mov, MovimentacaoEstoqueDTO.class))
                .collect(Collectors.toList());
    }

    public MovimentacaoEstoqueDTO adicionarMovimentacao(MovimentacaoEstoqueDTO movDTO) {
        MovimentacaoEstoque mov = mapper.map(movDTO, MovimentacaoEstoque.class);
        mov.setData(LocalDateTime.now());
        mov = movimentacaoRepository.save(mov);
        return mapper.map(mov, MovimentacaoEstoqueDTO.class);
    }

    public String deletarMovimentacao(Integer id) {
        MovimentacaoEstoque mov = movimentacaoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Movimentação não existente"));
        movimentacaoRepository.delete(mov);
        return "Movimentação deletada com sucesso";
    }

}
