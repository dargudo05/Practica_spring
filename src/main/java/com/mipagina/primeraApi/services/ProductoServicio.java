package com.mipagina.primeraApi.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.mipagina.primeraApi.DTO.ProductoDTO;
import com.mipagina.primeraApi.exceptions.DuplicatedDataException;
import com.mipagina.primeraApi.exceptions.ResourceNotFoundException;
import com.mipagina.primeraApi.models.CategoriaEntidad;
import com.mipagina.primeraApi.models.ProductoEntidad;
import com.mipagina.primeraApi.repository.CategoriaRepositorio;
import com.mipagina.primeraApi.repository.ProductoRepositorio;

@Service
public class ProductoServicio {

    final private ProductoRepositorio productoRepositorio;
    final private CategoriaRepositorio categoriaRepositorio;

    public ProductoServicio(ProductoRepositorio productoRepositorio, CategoriaRepositorio categoriaRepositorio) {
        this.productoRepositorio = productoRepositorio;
        this.categoriaRepositorio = categoriaRepositorio;
    }

    public List<ProductoEntidad> listarTodo() {
        return productoRepositorio.findAll();

    }

    public ProductoEntidad buscarPorId(Long id) {
        Optional<ProductoEntidad> resultado = productoRepositorio.findById(id);

        if (resultado.isEmpty()) {
            throw new ResourceNotFoundException("El ID no existe.");
        }
        return resultado.get();
    }

    public ProductoEntidad buscarPorNombre(String nombre) {
        Optional<ProductoEntidad> resultado = productoRepositorio.findByNombre(nombre);

        if (resultado.isEmpty()) {
            throw new ResourceNotFoundException("El nombre no existe.");
        }
        return resultado.get();

    }

    public ProductoEntidad guardarProducto(ProductoDTO atributos) {
        
        if (productoRepositorio.findByNombre(atributos.getNombre()).isPresent()) {
            throw new DuplicatedDataException("El nombre ingresado ya existe. Para realizarle cambios, edite ese producto.");
        }

        Optional<CategoriaEntidad> categoria = categoriaRepositorio.findByNombre(atributos.getCategoria());

        if (categoria.isEmpty()) {
            throw new ResourceNotFoundException("La categoría ingresada no existe.");
        }

        CategoriaEntidad categoriaFinal = categoria.get();

        return productoRepositorio.save(new ProductoEntidad(atributos.getNombre(), categoriaFinal, atributos.getPrecio()));          

    }

    public ProductoEntidad editarProducto(Long id, ProductoDTO atributos) {
        Optional<ProductoEntidad> producto = productoRepositorio.findById(id);
        if (producto.isEmpty()) {
            throw new ResourceNotFoundException("El ID del producto ingresado no existe.");
        }

        ProductoEntidad productoFinal = producto.get();

        Optional<CategoriaEntidad> categoria = categoriaRepositorio.findByNombre(atributos.getCategoria());
        if (categoria.isEmpty()) {
            throw new ResourceNotFoundException("La categoría ingresada no existe.");
        }

        CategoriaEntidad categoriaFinal = categoria.get();

        productoFinal.setNombre(atributos.getNombre());
        productoFinal.setCategoria(categoriaFinal);
        productoFinal.setPrecio(atributos.getPrecio());

        return productoRepositorio.save(productoFinal); 
    }

    public String eliminar(Long id) {
        Optional<ProductoEntidad> producto = productoRepositorio.findById(id);

        if (producto.isEmpty()) {
            throw new ResourceNotFoundException("El ID a eliminar no existe.");
        }

        ProductoEntidad productoFinal = producto.get();

        productoRepositorio.delete(productoFinal); 

        return "El producto ha sido eliminado con éxito.";
    }

    public List<ProductoEntidad> porPrecioMayorA(Float precio) {
        return productoRepositorio.precioMayorA(precio);
    }

    public List<ProductoEntidad> porRangoDePrecio(Float desde, Float hasta) {
        return productoRepositorio.precioRango(desde, hasta);
    }

     public List<ProductoEntidad> filtrarPorCategoria(CategoriaEntidad categoria) {
        return productoRepositorio.filtrarPorCategoria(categoria);
    }

}
