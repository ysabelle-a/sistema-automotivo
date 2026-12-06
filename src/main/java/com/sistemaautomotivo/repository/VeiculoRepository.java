package com.sistemaautomotivo.repository;

import com.sistemaautomotivo.model.Veiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.math.BigDecimal;

import java.util.List;

public interface VeiculoRepository extends JpaRepository<Veiculo, Long> {

    List<Veiculo> findByAno(Integer ano);
    List<Veiculo> findByDisponivel(Boolean disponivel);
    List<Veiculo> findByModeloId(Long modeloId);
    List<Veiculo> findByModeloMarcaId(Long marcaId);
    List<Veiculo> findByPrecoLessThanEqual(BigDecimal preco);
}