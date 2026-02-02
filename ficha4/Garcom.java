package ficha4;

public class Garcom implements Runnable {
    private FilaDePedidos fila;
    private String nome;
    private int pratosServidos = 0;
    
    public Garcom(FilaDePedidos fila, String nome) {
        this.fila = fila;
        this.nome = nome;
    }
    
    @Override
    public void run() {
        System.out.println(nome + " começou!");
        
        try {
            while (!Thread.interrupted()) {
                String prato = fila.retirarPedido();
                
                System.out.println(nome + " servindo: " + prato);
                Thread.sleep(3000);
                
                pratosServidos++;
                System.out.println(nome + " serviu: " + prato);
            }
        } catch (InterruptedException e) {
            System.out.println(nome + " interrompido.");
            Thread.currentThread().interrupt();
        }
        
        System.out.println(nome + " serviu " + pratosServidos + " pratos.");
    }
}
