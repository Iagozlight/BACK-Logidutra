package br.com.uniamerica.logidutra.service;

import br.com.uniamerica.logidutra.controller.dto.RomaneiosRequest;
import br.com.uniamerica.logidutra.entity.*;
import br.com.uniamerica.logidutra.repository.ClienteRepository;
import br.com.uniamerica.logidutra.repository.ProdutoRepository;
import br.com.uniamerica.logidutra.repository.RomaneiosRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class RomaneiosService {

    private final RomaneiosRepository romaneiosRepository;
    private final ClienteRepository clienteRepository;
    private final ProdutoRepository produtoRepository;
    private final VeiculoService veiculoService;
    private final UsuarioService usuarioService;


    @Transactional
    public Romaneios salvar(RomaneiosRequest romaneiosRequest){

        log.info("Criando romaneio para data {}", romaneiosRequest.data());

        VeiculoEntity veiculo = veiculoService.buscarPorId(romaneiosRequest.veiculoId());
        Usuario motorista = usuarioService.buscarPorId(romaneiosRequest.usuarioId());

        Romaneios romaneios = new Romaneios();
        romaneios.setData(romaneiosRequest.data());
        romaneios.setVeiculo(veiculo);
        romaneios.setUsuario(motorista);
        List<Entrega> entregas = romaneiosRequest.entregas();

        for (Entrega entrega : entregas) {
            entrega.setRomaneio(romaneios);
        }

        romaneios.setEntregas(entregas);

        Romaneios salvo = romaneiosRepository.save(romaneios);
        log.info("Romaneio {} criado", salvo.getId());
        return salvo;
    }

    public List <Romaneios> listar (){
        return this.romaneiosRepository.findAll();
    }

    public Romaneios buscarPorId (long id){
        return this.romaneiosRepository.findById(id)
                .orElseThrow(
                        () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Romaneio " + id + " não encontrado")
                );
    }

    @Transactional
    public Romaneios atualizar (long id, RomaneiosRequest romaneiosRequest) {
        Romaneios romaneios = this.buscarPorId(id);

        romaneios.setData(romaneiosRequest.data());

        romaneios.setVeiculo(veiculoService.buscarPorId(romaneiosRequest.veiculoId()));
        romaneios.setUsuario(usuarioService.buscarPorId(romaneiosRequest.usuarioId()));
        if (romaneiosRequest.entregas() != null) {
            romaneiosRequest.entregas().forEach(entrega -> entrega.setRomaneio(romaneios));
            romaneios.setEntregas(romaneiosRequest.entregas());
        }

        return romaneiosRepository.save(romaneios);
    }

    @Transactional
    public Romaneios atualizarParcial (long id, RomaneiosRequest romaneiosRequest){
        Romaneios romaneios = this.buscarPorId(id);

        if (romaneiosRequest.data() != null) romaneios.setData(romaneiosRequest.data());
        if (romaneiosRequest.veiculoId() != null) romaneios.setVeiculo(veiculoService.buscarPorId(romaneiosRequest.veiculoId()));
        if (romaneiosRequest.usuarioId() != null) romaneios.setUsuario(usuarioService.buscarPorId(romaneiosRequest.usuarioId()));
        if (romaneiosRequest.entregas() != null) {
            romaneiosRequest.entregas().forEach(entrega -> entrega.setRomaneio(romaneios));
            romaneios.setEntregas(romaneiosRequest.entregas());
        }

        return romaneiosRepository.save(romaneios);
    }

    @Transactional
    public void deletarPorID(long id) {
        Romaneios romaneio = this.buscarPorId(id);
        this.romaneiosRepository.delete(romaneio);
    }
}
