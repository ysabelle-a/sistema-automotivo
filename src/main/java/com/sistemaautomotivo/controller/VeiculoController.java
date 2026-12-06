package com.sistemaautomotivo.controller;

import com.sistemaautomotivo.model.Veiculo;
import com.sistemaautomotivo.service.VeiculoService;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

import java.util.List;

@RestController
@RequestMapping("/veiculos")
public class VeiculoController {

    private final VeiculoService veiculoService;

    public VeiculoController(VeiculoService veiculoService) {
        this.veiculoService = veiculoService;
    }

    @PostMapping
    public Veiculo salvar(@RequestBody Veiculo veiculo) {
        return veiculoService.salvar(veiculo);
    }

    @GetMapping
    public List<Veiculo> listarTodos() {
        return veiculoService.listarTodos();
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        veiculoService.excluir(id);
    }

    @PutMapping("/{id}")
    public Veiculo atualizar(@PathVariable Long id, @RequestBody Veiculo veiculo) {
        return veiculoService.atualizar(id, veiculo);
    }

    @GetMapping("/ano/{ano}")
    public List<Veiculo> buscarPorAno(@PathVariable Integer ano) {
        return veiculoService.buscarPorAno(ano);
    }

    @GetMapping("/disponibilidade/{disponivel}")
    public List<Veiculo> buscarPorDisponibilidade(@PathVariable Boolean disponivel) {
        return veiculoService.buscarPorDisponibilidade(disponivel);
    }

    @GetMapping("/modelo/{modeloId}")
    public List<Veiculo> buscarPorModelo(@PathVariable Long modeloId) {
        return veiculoService.buscarPorModelo(modeloId);
    }

    @GetMapping("/marca/{marcaId}")
    public List<Veiculo> buscarPorMarca(@PathVariable Long marcaId) {
        return veiculoService.buscarPorMarca(marcaId);
    }

    @GetMapping("/preco-maximo")
    public List<Veiculo> buscarPorPrecoMaximo(@RequestParam BigDecimal preco) {
        return veiculoService.buscarPorPrecoMaximo(preco);
    }

}