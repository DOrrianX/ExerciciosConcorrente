package ficha1.exe1;

import java.util.ArrayList;


public class EComerce{
    public static void main(String[] args) {
        ArrayList<Pedido> listaObj = new ArrayList<>();

        Pedido p1 = new Pedido(142, "Gustavo", 81.79);
        Pedido p2 = new Pedido(265, "Marcelo", 47.23);
        Pedido p3 = new Pedido(793, "Clara", 39.99);

       

        listaObj.add(p1);
        listaObj.add(p2);
        listaObj.add(p3);
        
        Thread t1 = new Thread(new ProcessadorDePedidos(listaObj));
        t1.start();
        Thread t2 = new Thread(new ProcessadorDePedidos(listaObj));
        t2.start();
        Thread t3 = new Thread(new ProcessadorDePedidos(listaObj));
        t3.start();

        t1.interrupt();
        t2.interrupt();
        t3.interrupt();
        
        
    }
    
}
