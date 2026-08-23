package com.restaurante.kitchen_api.modules.estoque;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.restaurante.kitchen_api.modules.estoque.dto.InsumoDtos.Request;
import com.restaurante.kitchen_api.modules.estoque.dto.InsumoDtos.Response;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InsumoService {

    private final InsumoRepository insumoRepository;

    public List<Response> listarTodos() {
        return insumoRepository.findAll().stream()
                .map(Response::from)
                .toList();
    }

    public Response listarInsumo(Long id) {
        return insumoRepository.findById(id)
                .map(Response::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Insumo não existente"));
    }

    public Response adicionarInsumo(Request request) {
        Insumo insumo = new Insumo();
        insumo.setNome(request.nome());
        insumo.setQuantidadeAtual(request.quantidadeAtual());
        insumo.setQuantidadeMinima(request.quantidadeMinima());
        insumo.setUnidadeMedida(request.unidadeMedida());
        insumo.setIdEmpresa(request.idEmpresa());
        return Response.from(insumoRepository.save(insumo));
    }

    public Response editarInsumo(Request request, Long id) {
        Insumo insumo = insumoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Insumo não existente"));

        if (request.nome() != null) insumo.setNome(request.nome());
        if (request.quantidadeAtual() != null) insumo.setQuantidadeAtual(request.quantidadeAtual());
        if (request.quantidadeMinima() != null) insumo.setQuantidadeMinima(request.quantidadeMinima());
        if (request.unidadeMedida() != null) insumo.setUnidadeMedida(request.unidadeMedida());
        if (request.idEmpresa() != null) insumo.setIdEmpresa(request.idEmpresa());

        return Response.from(insumoRepository.save(insumo));
    }

    public String deletarInsumo(Long id) {
        Insumo insumo = insumoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Insumo não existente"));
        insumoRepository.delete(insumo);
        return "Insumo deletado com sucesso";
    }
}
