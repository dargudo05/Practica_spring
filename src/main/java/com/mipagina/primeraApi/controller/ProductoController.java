package com.mipagina.primeraApi.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mipagina.primeraApi.models.PeticionGuardar;
import com.mipagina.primeraApi.models.ProductoEntidad;
import com.mipagina.primeraApi.services.ProductoServicio;

@RestController
@RequestMapping("/inventario")
public class ProductoController {
    
    private final ProductoServicio productoServicio;

    public ProductoController(ProductoServicio productoServicio) {
        this.productoServicio = productoServicio;
    } 

    @GetMapping
    public ResponseEntity<?> verInventario() {
        List<ProductoEntidad> respuesta = productoServicio.ListarTodo();
        if (respuesta == null || respuesta.isEmpty()) {
            return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body("El inventario está vacío.");
        }
        return ResponseEntity.ok("El inventario es:" + respuesta);
    }

    @PostMapping("/guardar")
    public ResponseEntity<String> guardarPar(@RequestBody PeticionGuardar peticion) {
        Integer id = peticion.getId();
        String nombre = peticion.getNombre();
        if (id == null || nombre == null) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body("El producto no ha podido ser guardado.");
        } else if (memoriaDb.buscarPorId(id) != null) {
            return ResponseEntity
                    .status(HttpStatus.CONFLICT)
                    .body("El ID ingresado ya existe.");
            
        }
        memoriaDb.guardar(id, nombre); 
        return ResponseEntity.ok("Producto guardado con éxito.");
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Integer id) {
        String resultado = memoriaDb.buscarPorId(id);

        if (resultado != null) {
            return ResponseEntity.ok(resultado); 
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("El elemento con ID " + id + " no se encuentra en el inventario.");
        }
    }

    @DeleteMapping("/eliminar/{id}")
    public ResponseEntity<String> eliminar(@PathVariable Integer id) {
        boolean eliminado = memoriaDb.eliminar(id); 

        if (eliminado) {
            return ResponseEntity.ok("Registro " + id + " eliminado correctamente.");
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                                .body("No se pudo eliminar. El ID " + id + " no existe.");
        }
    }

}
