package com.restaurante.kitchen_api.modules.mesa;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.restaurante.kitchen_api.modules.mesa.dto.MesaDtos.Request;
import com.restaurante.kitchen_api.modules.mesa.dto.MesaDtos.Response;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MesaService {

    private final MesaRepository mesaRepository;

    public List<Response> listarTodas() {
        return mesaRepository.findAll().stream()
                .map(Response::from)
                .toList();
    }

    public Response listarMesa(Long id) {
        return mesaRepository.findById(id)
                .map(Response::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Mesa não existente"));
    }

    public Response adicionarMesa(Request request) {
        Mesa mesa = new Mesa();
        mesa.setNumero(request.numero());
        mesa.setIdEmpresa(request.idEmpresa());
        return Response.from(mesaRepository.save(mesa));
    }

    public Response editarMesa(Request request, Long id) {
        Mesa mesa = mesaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Mesa não existente"));

        if (request.numero() != null) mesa.setNumero(request.numero());
        if (request.idEmpresa() != null) mesa.setIdEmpresa(request.idEmpresa());

        return Response.from(mesaRepository.save(mesa));
    }

    public String deletarMesa(Long id) {
        Mesa mesa = mesaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Mesa não existente"));
        mesaRepository.delete(mesa);
        return "Mesa deletada com sucesso";
    }
}
