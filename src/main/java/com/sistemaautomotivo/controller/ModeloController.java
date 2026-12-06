package com.sistemaautomotivo.controller;

import com.sistemaautomotivo.model.Modelo;
import com.sistemaautomotivo.service.ModeloService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/modelos")
public class ModeloController {

    private final ModeloService modeloService;

    public ModeloController(ModeloService modeloService) {
        this.modeloService = modeloService;
    }

    @PostMapping
    public Modelo salvar(@RequestBody Modelo modelo) {
        return modeloService.salvar(modelo);
    }

    @GetMapping
    public List<Modelo> listarTodos() {
        return modeloService.listarTodos();
    }

}