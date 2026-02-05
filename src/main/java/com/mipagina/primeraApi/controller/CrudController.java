package com.mipagina.primeraApi.controller;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mipagina.primeraApi.repository.MemoriaDb;

@RestController
@RequestMapping("/inventario")
public class CrudController {
    public static class PeticionGuardar {
        public Integer id;  
        public String nombre; 
    }

    private MemoriaDb<Integer, String> memoriaDb;

    public CrudController(MemoriaDb<Integer, String> memoriaDb) {
        this.memoriaDb = memoriaDb;
    }

    /* @GetMapping
    public List<String> InventarioCompleto() {
        return MemoriaDb.obtenerTodos();
    } */

    @GetMapping
    public String verInventario() {
        return "El inventario es:" + memoriaDb.obtenerTodos();
    }

    @PostMapping("/guardar")
    public void guardarPar(@RequestBody PeticionGuardar peticion) {
        memoriaDb.guardar(peticion.id, peticion.nombre); 
    }

    @GetMapping("/{tipo}")
    public Optional<String> buscarPorTipo(@PathVariable Integer tipo) {
        return memoriaDb.buscarPorTipo(tipo);
    }

    @DeleteMapping("/eliminar/{tipo}")
    public void eliminar(@PathVariable Integer tipo) {
        memoriaDb.eliminar(tipo);
    }

    /*@GetMapping("/holadatos/{nombre}/{edad}")
    public String holaConDatos(@PathVariable String nombre, @PathVariable int edad) {
        return "Mi nombre es " + nombre + " y tengo "+ edad + "años";
    }*/

}
