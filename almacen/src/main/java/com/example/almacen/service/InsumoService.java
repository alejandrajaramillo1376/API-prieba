package com.example.almacen.service;

import com.example.almacen.model.Insumo;
import com.example.almacen.repository.InsumoRepository;
import com.example.almacen.exeption.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InsumoService {

    private final InsumoRepository repository;

    public InsumoService(InsumoRepository repository) {
        this.repository = repository;
    }

    // GET /insumos
    public List<Insumo> listarActivos() {
        return repository.findByActivoTrue();
    }

    // GET /insumos/{id}
    public Insumo obtenerPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Insumo no encontrado con ID: " + id));
    }

    // POST /insumos
    public Insumo crear(Insumo insumo) {
        return repository.save(insumo);
    }

    // PUT /insumos/{id}
    public Insumo actualizar(Long id, Insumo datos) {
        Insumo insumo = obtenerPorId(id);

        insumo.setNombre(datos.getNombre());
        insumo.setCategoria(datos.getCategoria());
        insumo.setPrecio(datos.getPrecio());
        insumo.setStock(datos.getStock());

        return repository.save(insumo);
    }

    // DELETE lógico
    public void desactivar(Long id) {
        Insumo insumo = obtenerPorId(id);
        insumo.setActivo(false);
        repository.save(insumo);
    }

    // Stock bajo
    public List<Insumo> stockBajo(Integer limite) {
        return repository.findByStockLessThanAndActivoTrue(limite);
    }
}