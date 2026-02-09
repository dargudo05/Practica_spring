package com.mipagina.primeraApi.services;

import java.util.List;
import java.util.Optional;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import com.mipagina.primeraApi.models.ProductoEntidad;
import com.mipagina.primeraApi.repository.ProductoRepositorio;

@Service
public class ProductoServicio {

    final private ProductoRepositorio productoRepositorio;

    public ProductoServicio(ProductoRepositorio productoRepositorio) {
        this.productoRepositorio = productoRepositorio;
    }

    public List<ProductoEntidad> ListarTodo() {
        return productoRepositorio.findAll();

    }

    @EventListener(ApplicationReadyEvent.class)
    public void mantenerBD() {
        final Optional<ProductoEntidad> productoEncontrado = productoRepositorio.findById(1L);

        if (productoEncontrado.isEmpty()) {
            System.out.println("El producto no ha sido encontrado");
        } else {
            System.out.println("El producto ha sido encontrado");
        }

    }

}
