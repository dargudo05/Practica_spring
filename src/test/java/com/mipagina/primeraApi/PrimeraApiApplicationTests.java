package com.mipagina.primeraApi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.mipagina.primeraApi.DTO.ProductoDTO;
import com.mipagina.primeraApi.models.CategoriaEntidad;
import com.mipagina.primeraApi.models.ProductoEntidad;
import com.mipagina.primeraApi.services.ProductoServicio;

import jakarta.transaction.Transactional;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest 
@AutoConfigureMockMvc
@Transactional
class PrimeraApiApplicationTests {

	@Autowired
	private ProductoServicio productoServicio;

    @Autowired
    private MockMvc mockMvc; 

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void cuandoSeGuardaProductoValido_entoncesRetorna200Ok() throws Exception {

        ProductoEntidad producto = new ProductoEntidad("Manzana",  new CategoriaEntidad("FRUTA", "Lo que sea."), 0.25F);

        mockMvc.perform(post("/inventario/guardar")
                .contentType(MediaType.APPLICATION_JSON) 
                .content(objectMapper.writeValueAsString(producto))) 
                .andExpect(status().isOk()) 
                .andExpect(content().string("Producto guardado con éxito."));
    }

    @Test
    void cuandoSeGuardaProductoSinNombre_entoncesRetorna400BadRequest() throws Exception {
        
        ProductoEntidad productoInvalido = new ProductoEntidad("Manzana", null, 0.25F);

        mockMvc.perform(post("/inventario/guardar")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(productoInvalido)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("El producto no ha podido ser guardado."));
    }

	@Test
    void cuandoSeBuscaPruebaYSeEncuentra_entoncesRetorna200Ok() throws Exception {

        ProductoDTO producto = new ProductoDTO("Prueba", "FRUTA", 0.25F);
		productoServicio.guardarProducto(producto); 

        mockMvc.perform(get("/inventario/buscar")
                .contentType(MediaType.APPLICATION_JSON)) 
                .andExpect(status().isOk());
    }
}