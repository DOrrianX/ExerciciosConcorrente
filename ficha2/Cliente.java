package ficha2;


public class Cliente implements Runnable {
    Estoque e;
    String clienteID;
    public Cliente(Estoque e, String clienteID ){
        this.e=e;
        this.clienteID=clienteID;

    }
    @Override
    public void run(){
        boolean compra=e.comprarProduto();
        if (compra == true){
            System.out.println("Compra do cliente "+clienteID+" sucedida!");
        } else {
            System.out.println("Compra do cliente "+clienteID+" falha!");
        }
    }


}
