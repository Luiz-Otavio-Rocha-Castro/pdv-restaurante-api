package com.restaurante.kitchen_api.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.restaurante.kitchen_api.dto.FichaTecnicaDTO;
import com.restaurante.kitchen_api.model.FichaTecnica;
import com.restaurante.kitchen_api.repository.FichaTecnicaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FichaTecnicaService {

    private final FichaTecnicaRepository fichaTecnicaRepository;
    private final ModelMapper mapper;

    public List<FichaTecnicaDTO> listarTodas() {
        List<FichaTecnica> fichas = fichaTecnicaRepository.findAll();
        return fichas.stream()
                .map(ficha -> mapper.map(ficha, FichaTecnicaDTO.class))
                .collect(Collectors.toList());
    }

    public FichaTecnicaDTO listarFichaTecnica(Integer id) {
        FichaTecnica ficha = fichaTecnicaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ficha técnica não existente"));
        return mapper.map(ficha, FichaTecnicaDTO.class);
    }

    public FichaTecnicaDTO adicionarFichaTecnica(FichaTecnicaDTO fichaDTO) {
        FichaTecnica ficha = mapper.map(fichaDTO, FichaTecnica.class);
        ficha = fichaTecnicaRepository.save(ficha);
        return mapper.map(ficha, FichaTecnicaDTO.class);
    }

    public FichaTecnicaDTO editarFichaTecnica(FichaTecnicaDTO fichaDTO, Integer id) {
        FichaTecnica ficha = fichaTecnicaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ficha técnica não existente"));

        fichaDTO.setId(id);
        mapper.map(fichaDTO, ficha);
        ficha = fichaTecnicaRepository.save(ficha);
        return mapper.map(ficha, FichaTecnicaDTO.class);
    }

    public String deletarFichaTecnica(Integer id) {
        FichaTecnica ficha = fichaTecnicaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ficha técnica não existente"));
        fichaTecnicaRepository.delete(ficha);
        return "Ficha técnica deletada com sucesso";
    }

}
