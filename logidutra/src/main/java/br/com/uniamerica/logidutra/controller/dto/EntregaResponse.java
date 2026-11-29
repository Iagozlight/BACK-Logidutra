package br.com.uniamerica.logidutra.controller.dto;

import java.util.List;

import br.com.uniamerica.logidutra.entity.ClienteEntity;
import br.com.uniamerica.logidutra.entity.Entrega;
import br.com.uniamerica.logidutra.entity.Produto;

public record EntregaResponse(
    Long id,
    ClienteEntity cliente,
    List<Produto> produtos
) {
    public static EntregaResponse de(Entrega entrega){
        return new EntregaResponse(entrega.getId(), entrega.getCliente(), entrega.getProdutos());
    }
}
