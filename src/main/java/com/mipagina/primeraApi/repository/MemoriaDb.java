package com.mipagina.primeraApi.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

@Component
public class MemoriaDb<K, V> {

    private final Map<K, V> tabla = new HashMap<>();

    public void guardar(K llave, V valor) {
        tabla.put(llave, valor);
    }

    public V buscarPorId(K llave) {
        return tabla.get(llave);
    }

    public List<V> obtenerTodos() {
        return new ArrayList<>(tabla.values());
    }

    public boolean eliminar(K llave) {
        if (tabla.get(llave) == null) return false;
        tabla.remove(llave);
        return true;
    }

    public boolean existe(K llave) {
        return tabla.containsKey(llave);
    }
}
