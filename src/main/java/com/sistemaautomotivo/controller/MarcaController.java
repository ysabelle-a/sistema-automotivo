package com.sistemaautomotivo.controller;

import com.sistemaautomotivo.model.Marca;
import com.sistemaautomotivo.service.MarcaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/marcas")
public class MarcaController {

    private final MarcaService marcaService;

    public MarcaController(MarcaService marcaService) {
        this.marcaService = marcaService;
    }

    @PostMapping
    public Marca salvar(@RequestBody Marca marca) {
        return marcaService.salvar(marca);
    }

    @GetMapping
    public List<Marca> listarTodas() {
        return marcaService.listarTodas();
    }

}