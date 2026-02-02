package ficha6;

public class Computador implements Runnable {
    private int numero;
    private Object lock;
    private volatile boolean encerrado = false;
    
    public Computador(int numero, Object lock) {
        this.numero = numero;
        this.lock = lock;
    }
    
    @Override
    public void run() {
        try {
            while (!encerrado && !Thread.interrupted()) {
                operar();
                aguardarLiberacao();
            }
        } catch (InterruptedException e) {
            System.out.println("Computador " + numero + " interrompido.");
        }
        System.out.println("Computador " + numero + " encerrado.");
    }
    
    private void operar() throws InterruptedException {
        System.out.println("Computador " + numero + " operando...");
        Thread.sleep(2000);
    }
    
    private void aguardarLiberacao() throws InterruptedException {
        synchronized (lock) {
            System.out.println("Computador " + numero + " aguardando liberação.");
            lock.wait();
        }
    }
    
    public void encerrar() {
        this.encerrado = true;
    }
}
