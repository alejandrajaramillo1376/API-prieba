package com.example.almacen.exeption;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String mensaje) {
        super(mensaje);
    }
}
//Creamos nuestra exepción para cuando el insumo no exista