package com.restaurante.kitchen_api.modules.estoque.ficha;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.restaurante.kitchen_api.modules.estoque.ficha.dto.FichaTecnicaDtos.Request;
import com.restaurante.kitchen_api.modules.estoque.ficha.dto.FichaTecnicaDtos.Response;
import com.restaurante.kitchen_api.modules.estoque.InsumoRepository;
import com.restaurante.kitchen_api.modules.produto.ProdutoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FichaTecnicaService {

    private final FichaTecnicaRepository fichaTecnicaRepository;
    private final ProdutoRepository produtoRepository;
    private final InsumoRepository insumoRepository;

    public List<Response> listarTodas() {
        return fichaTecnicaRepository.findAll().stream()
                .map(Response::from)
                .toList();
    }

    public Response listarFichaTecnica(Long id) {
        return fichaTecnicaRepository.findById(id)
                .map(Response::from)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ficha técnica não existente"));
    }

    public Response adicionarFichaTecnica(Request request) {
        FichaTecnica ficha = new FichaTecnica();
        if (request.idProduto() != null) {
            ficha.setProduto(produtoRepository.getReferenceById(request.idProduto()));
        }
        if (request.idInsumo() != null) {
            ficha.setInsumo(insumoRepository.getReferenceById(request.idInsumo()));
        }
        ficha.setQntdInsumo(request.qntdInsumo());
        return Response.from(fichaTecnicaRepository.save(ficha));
    }

    public Response editarFichaTecnica(Request request, Long id) {
        FichaTecnica ficha = fichaTecnicaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ficha técnica não existente"));

        if (request.qntdInsumo() != null) ficha.setQntdInsumo(request.qntdInsumo());
        if (request.idProduto() != null) ficha.setProduto(produtoRepository.getReferenceById(request.idProduto()));
        if (request.idInsumo() != null) ficha.setInsumo(insumoRepository.getReferenceById(request.idInsumo()));

        return Response.from(fichaTecnicaRepository.save(ficha));
    }

    public String deletarFichaTecnica(Long id) {
        FichaTecnica ficha = fichaTecnicaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Ficha técnica não existente"));
        fichaTecnicaRepository.delete(ficha);
        return "Ficha técnica deletada com sucesso";
    }
}
