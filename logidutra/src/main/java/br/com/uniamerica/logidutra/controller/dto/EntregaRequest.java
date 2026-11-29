package br.com.uniamerica.logidutra.controller.dto;

import java.util.List;

import br.com.uniamerica.logidutra.entity.ClienteEntity;
import br.com.uniamerica.logidutra.entity.Produto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

public record EntregaRequest(
    @NotBlank ClienteRequest cliente,
    @NotEmpty List<ProdutoRequest> produtos
) {

}
