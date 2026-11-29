package br.com.uniamerica.logidutra.controller.dto;

import br.com.uniamerica.logidutra.entity.Entrega;
import br.com.uniamerica.logidutra.entity.Romaneios;

import java.time.LocalDate;
import java.util.List;

public record RomaneiosResponse (
        Long id,
        LocalDate data,
        VeiculoResponse veiculo,
        UsuarioResponse motorista,
        List<EntregaResponse> entregas
){

    public static RomaneiosResponse de (Romaneios romaneios){
        return new RomaneiosResponse(
                romaneios.getId(),
                romaneios.getData(),
                VeiculoResponse.de(romaneios.getVeiculo()),
                UsuarioResponse.de(romaneios.getUsuario()),
                romaneios.getEntregas().stream().map(entrega -> EntregaResponse.de(entrega)).toList()
        );
    }
}
