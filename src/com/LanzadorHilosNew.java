package com;

public class LanzadorHilosNew {
    public static void main(String[] args) {
        Thread h = new Thread(new Hilos("runneable"));
        h.start();
        
        try {
            Thread.sleep(50);
        System.out.println(h.getName() + " -> " + h.getState());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}