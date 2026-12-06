package com.sistemaautomotivo.service;

import com.sistemaautomotivo.model.Veiculo;
import com.sistemaautomotivo.repository.VeiculoRepository;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;

import java.util.List;

@Service
public class VeiculoService {

    private final VeiculoRepository veiculoRepository;

    public VeiculoService(VeiculoRepository veiculoRepository) {
        this.veiculoRepository = veiculoRepository;
    }

    public Veiculo salvar(Veiculo veiculo) {
        return veiculoRepository.save(veiculo);
    }

    public List<Veiculo> listarTodos() {
        return veiculoRepository.findAll();
    }

    public void excluir(Long id) {
        veiculoRepository.deleteById(id);
    }

    public Veiculo atualizar(Long id, Veiculo dadosAtualizados) {
        Veiculo veiculo = veiculoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Veículo não encontrado"));

        veiculo.setPreco(dadosAtualizados.getPreco());
        veiculo.setQuilometragem(dadosAtualizados.getQuilometragem());
        veiculo.setDisponivel(dadosAtualizados.getDisponivel());

        return veiculoRepository.save(veiculo);
    }

    public List<Veiculo> buscarPorAno(Integer ano) {
        return veiculoRepository.findByAno(ano);
    }

    public List<Veiculo> buscarPorDisponibilidade(Boolean disponivel) {
        return veiculoRepository.findByDisponivel(disponivel);
    }

    public List<Veiculo> buscarPorModelo(Long modeloId) {
        return veiculoRepository.findByModeloId(modeloId);
    }

    public List<Veiculo> buscarPorMarca(Long marcaId) {
        return veiculoRepository.findByModeloMarcaId(marcaId);
    }

    public List<Veiculo> buscarPorPrecoMaximo(BigDecimal preco) {
        return veiculoRepository.findByPrecoLessThanEqual(preco);
    }
}