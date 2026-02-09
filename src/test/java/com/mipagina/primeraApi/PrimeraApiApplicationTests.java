package com.mipagina.primeraApi;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.mipagina.primeraApi.models.PeticionGuardar;

import tools.jackson.databind.ObjectMapper;

@SpringBootTest 
@AutoConfigureMockMvc
class PrimeraApiApplicationTests {

    @Autowired
    private MockMvc mockMvc; 

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void cuandoSeGuardaProductoValido_entoncesRetorna200Ok() throws Exception {

        PeticionGuardar producto = new PeticionGuardar(1, "Laptop");

        mockMvc.perform(post("/inventario/guardar")
                .contentType(MediaType.APPLICATION_JSON) 
                .content(objectMapper.writeValueAsString(producto))) 
                .andExpect(status().isOk()) 
                .andExpect(content().string("Producto guardado con éxito."));
    }

    @Test
    void cuandoSeGuardaProductoSinNombre_entoncesRetorna400BadRequest() throws Exception {
        
        PeticionGuardar productoInvalido = new PeticionGuardar(2, null);

        mockMvc.perform(post("/inventario/guardar")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(productoInvalido)))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("El producto no ha podido ser guardado."));
    }
}