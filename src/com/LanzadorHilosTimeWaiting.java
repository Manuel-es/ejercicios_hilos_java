package com;

public class LanzadorHilosTimeWaiting {
   public static void main(String[] args) throws InterruptedException {
        Thread t = new Thread(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException ignored) { }
        }, "tiempo");

        t.start();                     
        Thread.sleep(50);              
        //Thread.sleep(10);  
        System.out.println(t.getName() + " -> " + t.getState()); 
    }
}