package com.restaurante.kitchen_api.modules.estoque.movimentacao;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.restaurante.kitchen_api.modules.estoque.InsumoRepository;
import com.restaurante.kitchen_api.modules.estoque.movimentacao.dto.MovimentacaoDtos.Request;
import com.restaurante.kitchen_api.modules.estoque.movimentacao.dto.MovimentacaoDtos.Response;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MovimentacaoEstoqueService {

    private final MovimentacaoEstoqueRepository movimentacaoRepository;
    private final InsumoRepository insumoRepository;

    public List<Response> listarTodas() {
        return movimentacaoRepository.findAll().stream()
                .map(Response::from)
                .toList();
    }

    public Response listarMovimentacao(Long id) {
        return movimentacaoRepository.findById(id)
                .map(Response::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Movimentação não existente"));
    }

    public List<Response> listarPorInsumo(Long idInsumo) {
        return movimentacaoRepository.findByInsumoId(idInsumo).stream()
                .map(Response::from)
                .toList();
    }

    public Response adicionarMovimentacao(Request request) {
        MovimentacaoEstoque mov = new MovimentacaoEstoque();
        if (request.idInsumo() != null) {
            mov.setInsumo(insumoRepository.getReferenceById(request.idInsumo()));
        }
        mov.setQuantidade(request.quantidade());
        mov.setTipo(request.tipo());
        return Response.from(movimentacaoRepository.save(mov));
    }

    public String deletarMovimentacao(Long id) {
        MovimentacaoEstoque mov = movimentacaoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Movimentação não existente"));
        movimentacaoRepository.delete(mov);
        return "Movimentação deletada com sucesso";
    }
}
