package ficha6;

import java.util.ArrayList;
import java.util.List;

public class GestorCentroEstagiario {
    private List<Thread> threadsComputadores;
    private List<Computador> computadores;
    private Object lock;
    
    public GestorCentroEstagiario() {
        this.threadsComputadores = new ArrayList<>();
        this.computadores = new ArrayList<>();
        this.lock = new Object();
    }
    
    public void adicionarComputador(int numero) {
        Computador comp = new Computador(numero, lock);
        Thread thread = new Thread(comp, "Thread-" + numero);
        
        computadores.add(comp);
        threadsComputadores.add(thread);
        
        System.out.println("Computador " + numero + " adicionado. Estado: " + thread.getState());
    }
    
    public void iniciarComputadores() {
        System.out.println("\nIniciando PCs");
        for (Thread thread : threadsComputadores) {
            thread.start();
        }
        try { Thread.sleep(500); } catch (InterruptedException e) {}
    }
    
    public void monitorarEstados() {
        System.out.println("\nMonitoramento");
        for (Thread thread : threadsComputadores) {
            System.out.println("Estado " + thread.getName() + ": " + thread.getState());
        }
    }
    
    public void liberarParaProximoCiclo() {
        System.out.println("\nLiberando para próximo ciclo...");
        synchronized (lock) {
            lock.notifyAll();
        }
        try { Thread.sleep(500); } catch (InterruptedException e) {}
    }
    
    public void encerrarCentro() {
        System.out.println("\nEncerrando");
        
        for (Computador comp : computadores) {
            comp.encerrar();
        }
        
        synchronized (lock) {
            lock.notifyAll();
        }
        
        for (Thread thread : threadsComputadores) {
            thread.interrupt();
        }
        
        for (Thread thread : threadsComputadores) {
            try {
                thread.join(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
    public List<Thread> getThreads() {
        return threadsComputadores;
    }
}
