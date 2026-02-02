package ficha1.exe1;

import java.util.ArrayList;


public class ProcessadorDePedidos implements Runnable {
    Pedido pedido;
    ArrayList<Pedido> lista;
    
    public ProcessadorDePedidos(ArrayList<Pedido> lista){

        this.lista = lista;
        
    }

    @Override
    public void run(){

        while (!lista.isEmpty()){

                pedido = lista.remove(0);
                System.out.println("\nProcessando o pedido ID:" + pedido.getID() + " do cliente " + pedido.getCliente() +"!\nO valor é: " + pedido.getValor() + "$" );
                try{Thread.sleep(2000);}catch(InterruptedException e){};
            
        }
        
        
    }
}
