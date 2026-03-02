package com.example.almacen.controller;

import com.example.almacen.model.Insumo;
import com.example.almacen.service.InsumoService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/insumos")
public class InsumoController {

    private final InsumoService service;

    public InsumoController(InsumoService service) {
        this.service = service;
    }

    // GET /insumos
    @GetMapping
    public List<Insumo> listar() {
        return service.listarActivos();
    }

    // GET /insumos/{id}
    @GetMapping("/{id}")
    public Insumo obtener(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    // POST /insumos
    @PostMapping
    public Insumo crear(@Valid @RequestBody Insumo insumo) {
        return service.crear(insumo);
    }

    // PUT /insumos/{id}
    @PutMapping("/{id}")
    public Insumo actualizar(@PathVariable Long id,
                             @Valid @RequestBody Insumo insumo) {
        return service.actualizar(id, insumo);
    }

    // DELETE /insumos/{id}
    @DeleteMapping("/{id}")
    public String desactivar(@PathVariable Long id) {
        service.desactivar(id);
        return "Insumo desactivado correctamente";
    }

    // GET /insumos/stock-bajo?limite=10
    @GetMapping("/stock-bajo")
    public List<Insumo> stockBajo(@RequestParam Integer limite) {
        return service.stockBajo(limite);
    }
}