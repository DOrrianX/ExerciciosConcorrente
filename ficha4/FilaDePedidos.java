package ficha4;

import java.util.LinkedList;
import java.util.Queue;

public class FilaDePedidos {
    private Queue<String> fila;
    private final int capacidadeMaxima;
    
    public FilaDePedidos(int capacidadeMaxima) {
        this.fila = new LinkedList<>();
        this.capacidadeMaxima = capacidadeMaxima;
    }
    
    public synchronized void adicionarPedido(String pedido) throws InterruptedException {
        while (fila.size() >= capacidadeMaxima) {
            System.out.println(" Fila cheia! Aguardando... (" + Thread.currentThread().getName() + ")");
            wait();
        }

        fila.add(pedido);
        System.out.println("Adicionado: " + pedido + " | Fila: " + fila.size() +
                           "/" + capacidadeMaxima + " (" + Thread.currentThread().getName() + ")");

        notifyAll();
    }

    public synchronized String retirarPedido() throws InterruptedException {
        while (fila.isEmpty()) {
            System.out.println("Fila vazia! Aguardando... (" + Thread.currentThread().getName() + ")");
            wait();
        }
        
        String pedido = fila.poll();
        System.out.println("[GARÇOM] Retirado: " + pedido + " | Fila: " + fila.size() + 
                           "/" + capacidadeMaxima + " (" + Thread.currentThread().getName() + ")");
        
        notifyAll();
        
        return pedido;
    }
    
    public synchronized int getTamanho() {
        return fila.size();
    }
}
