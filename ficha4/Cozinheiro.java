package ficha4;

public class Cozinheiro implements Runnable {
    private FilaDePedidos fila;
    private String nome;
    private int pratosPreparados = 0;
    
    public Cozinheiro(FilaDePedidos fila, String nome) {
        this.fila = fila;
        this.nome = nome;
    }
    
    @Override
    public void run() {
        System.out.println(nome + " começou!");
        
        try {
            while (!Thread.interrupted()) {
                pratosPreparados++;
                String prato = nome + " - Prato " + pratosPreparados;
                
                System.out.println(nome + " preparando: " + prato);
                Thread.sleep(2000);
                
                fila.adicionarPedido(prato);
            }
        } catch (InterruptedException e) {
            System.out.println(nome + " interrompido.");
            Thread.currentThread().interrupt();
        }
        
        System.out.println(nome + " preparou " + pratosPreparados + " pratos.");
    }
}
