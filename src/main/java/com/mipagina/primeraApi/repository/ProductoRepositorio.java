package com.mipagina.primeraApi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mipagina.primeraApi.models.ProductoEntidad;

public interface ProductoRepositorio extends JpaRepository<ProductoEntidad, Long> {

}
