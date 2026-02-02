package ficha2;

public class Estoque {
    private int quantidade;
    public Estoque (int quantidade){
        this.quantidade=quantidade;
    }

    boolean comprarProduto(){
        synchronized(this) {
            if (quantidade > 0) {
                quantidade -= 1;
                return true;
            } else{
                return false;
            }
        }
    }

    int getQuant(){
        return quantidade;
    }
}
