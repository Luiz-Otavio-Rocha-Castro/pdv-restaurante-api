package com.restaurante.kitchen_api.modules.estoque.movimentacao;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.restaurante.kitchen_api.modules.estoque.movimentacao.dto.MovimentacaoDtos.Request;
import com.restaurante.kitchen_api.modules.estoque.movimentacao.dto.MovimentacaoDtos.Response;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/movimentacoes")
@RequiredArgsConstructor
public class MovimentacaoEstoqueController {

    private final MovimentacaoEstoqueService movimentacaoEstoqueService;

    @GetMapping
    public List<Response> listarTodas() {
        return movimentacaoEstoqueService.listarTodas();
    }

    @GetMapping("/{id}")
    public Response listarMovimentacao(@PathVariable Long id) {
        return movimentacaoEstoqueService.listarMovimentacao(id);
    }

    @GetMapping("/insumo/{idInsumo}")
    public List<Response> listarPorInsumo(@PathVariable Long idInsumo) {
        return movimentacaoEstoqueService.listarPorInsumo(idInsumo);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Response adicionarMovimentacao(@RequestBody Request request) {
        return movimentacaoEstoqueService.adicionarMovimentacao(request);
    }

    @DeleteMapping("/{id}")
    public String deletarMovimentacao(@PathVariable Long id) {
        return movimentacaoEstoqueService.deletarMovimentacao(id);
    }
}
