package com;

public class LanzadorHilosTerminated {
  public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(new Hilos("finalizado"));
        t.start();
        t.join();
        System.out.println(t.getName() + " -> " + t.getState());
    }
}