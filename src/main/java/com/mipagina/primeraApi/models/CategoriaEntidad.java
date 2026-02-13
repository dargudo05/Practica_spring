package com.mipagina.primeraApi.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity(name = "categoria")
@Table(name = "categoria")
public class CategoriaEntidad {
    public CategoriaEntidad() {}

    public CategoriaEntidad(Long id, String nombre, String descripcion) {
        this.id = id;
        this.nombre= nombre;
        this.descripcion = descripcion;
    }

    public CategoriaEntidad(String nombre, String descripcion) {
        this.nombre= nombre;
        this.descripcion= descripcion;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column(length = 20, nullable = false)
    @NotBlank(message="El nombre de la categoría no puede estar vacío.")
    private String nombre;

    @Column(length = 200)
    private String descripcion;

    @OneToMany(mappedBy="categoria")
    @JsonManagedReference(value = "categoria_referencia")
    private List<ProductoEntidad> productos;

    //Getters y Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<ProductoEntidad> getProductos() {
        return productos;
    }

    public void setProductos(List<ProductoEntidad> productos) {
        this.productos = productos;
    }

    

    

}
