package com.restaurante.kitchen_api.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.restaurante.kitchen_api.dto.MesaDTO;
import com.restaurante.kitchen_api.model.Empresa;
import com.restaurante.kitchen_api.model.Mesa;
import com.restaurante.kitchen_api.repository.MesaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MesaService {

    private final MesaRepository mesaRepository;
    private final ModelMapper mapper;

    public List<MesaDTO> listarTodas() {
        List<Mesa> mesas = mesaRepository.findAll();
        return mesas.stream()
                .map(mesa -> mapper.map(mesa, MesaDTO.class))
                .collect(Collectors.toList());
    }

    public MesaDTO listarMesa(Integer id) {
        Mesa mesa = mesaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Mesa não existente"));
        return mapper.map(mesa, MesaDTO.class);
    }

    public MesaDTO adicionarMesa(MesaDTO mesaDTO) {
        Mesa mesa = mapper.map(mesaDTO, Mesa.class);
        mesa = mesaRepository.save(mesa);
        return mapper.map(mesa, MesaDTO.class);
    }

    public MesaDTO editarMesa(MesaDTO mesaDTO, Integer id) {
        Mesa mesa = mesaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Mesa não existente"));

        mesaDTO.setId(id);
        mapper.map(mesaDTO, mesa);
        mesa = mesaRepository.save(mesa);
        return mapper.map(mesa, MesaDTO.class);
    }

    public String deletarMesa(Integer id) {
        Mesa mesa = mesaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Mesa não existente"));
        mesaRepository.delete(mesa);
        return "Mesa deletada com sucesso";
    }

}
