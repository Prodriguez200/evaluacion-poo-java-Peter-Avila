package edu.cecade.tareas.util;

public class Validador {

    public static void textoNoVacio(String texto, String campo) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("El campo " + campo + " no puede estar vacío");
        }
    }


    public static void numeroPositivo(int numero, String campo) {
        if (numero <= 0) {
            throw new IllegalArgumentException("El campo " + campo + " debe ser mayor que cero");
        }
    }
}