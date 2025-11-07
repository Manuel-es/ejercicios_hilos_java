package com;
public class Hilos implements Runnable {
    private final String nombre;

    public Hilos(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public void run() {
        System.out.println("🟢 Iniciando hilo: " + nombre +
                           " en " + Thread.currentThread().getName());
        System.out.println("🔴 Finaliza hilo: " + nombre);
    }
}

