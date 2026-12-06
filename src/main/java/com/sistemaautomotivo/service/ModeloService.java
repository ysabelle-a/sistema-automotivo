package com.sistemaautomotivo.service;

import com.sistemaautomotivo.model.Modelo;
import com.sistemaautomotivo.repository.ModeloRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ModeloService {

    private final ModeloRepository modeloRepository;

    public ModeloService(ModeloRepository modeloRepository) {
        this.modeloRepository = modeloRepository;
    }

    public Modelo salvar(Modelo modelo) {
        return modeloRepository.save(modelo);
    }

    public List<Modelo> listarTodos() {
        return modeloRepository.findAll();
    }

}