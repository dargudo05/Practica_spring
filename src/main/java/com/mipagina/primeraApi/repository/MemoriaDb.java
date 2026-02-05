package com.mipagina.primeraApi.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Component;

@Component
public class MemoriaDb<K, V> {

    private final Map<K, V> tabla = new HashMap<>();

    public void guardar(K llave, V valor) {
        tabla.put(llave, valor);
    }

    public Optional<V> buscarPorTipo(K llave) {
        return Optional.ofNullable(tabla.get(llave));
    }

    public List<V> obtenerTodos() {
        return new ArrayList<>(tabla.values());
    }

    public void eliminar(K llave) {
        tabla.remove(llave);
    }

    public boolean existe(K llave) {
        return tabla.containsKey(llave);
    }
}
