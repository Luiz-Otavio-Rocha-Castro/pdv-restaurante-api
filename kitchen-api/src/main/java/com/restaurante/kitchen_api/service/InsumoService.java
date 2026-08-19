package com.restaurante.kitchen_api.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.restaurante.kitchen_api.dto.InsumoDTO;
import com.restaurante.kitchen_api.model.Insumo;
import com.restaurante.kitchen_api.repository.InsumoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InsumoService {

    private final InsumoRepository insumoRepository;
    private final ModelMapper mapper;

    public List<InsumoDTO> listarTodos() {
        List<Insumo> insumos = insumoRepository.findAll();
        return insumos.stream()
                .map(insumo -> mapper.map(insumo, InsumoDTO.class))
                .collect(Collectors.toList());
    }
    
    public InsumoDTO listarInsumo(Integer id) {
        Insumo insumo = insumoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Insumo não existente"));
        return mapper.map(insumo, InsumoDTO.class);
    }

    public InsumoDTO adicionarInsumo(InsumoDTO insumoDTO) {
        Insumo insumo = mapper.map(insumoDTO, Insumo.class);
        insumo = insumoRepository.save(insumo);
        return mapper.map(insumo, InsumoDTO.class);
    }

    public InsumoDTO editarInsumo(InsumoDTO insumoDTO, Integer id) {
        Insumo insumo = insumoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Insumo não existente"));

        insumoDTO.setId(id);
        mapper.map(insumoDTO, insumo);
        insumo = insumoRepository.save(insumo);
        return mapper.map(insumo, InsumoDTO.class);
    }

    public String deletarInsumo(Integer id) {
        Insumo insumo = insumoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Insumo não existente"));
        insumoRepository.delete(insumo);
        return "Insumo deletado com sucesso";
    }

}
