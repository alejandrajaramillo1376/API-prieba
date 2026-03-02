package com.example.almacen.repository;

import com.example.almacen.model.Insumo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InsumoRepository extends JpaRepository<Insumo, Long> {

    // Listar los activos
    List<Insumo> findByActivoTrue();

    // Stock bajo y activos
    List<Insumo> findByStockLessThanAndActivoTrue(Integer limite);

}