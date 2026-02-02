package ficha1.exe3;

public class ChatNotifier implements Runnable {
    public int counter;
    private Mensagem m;
    public ChatNotifier(Mensagem m, int counter){
        this.counter = counter * 1000;
        this.m=m;
        
    }

    @Override
    public void run(){
        System.out.println(m.getRemetente()+" enviou uma mensagem para "+m.getDestinatario()+": ");
        System.out.println(m.getConteudo()+"\n");
        try{
            Thread.sleep(counter);
        } catch (InterruptedException e) {}
    }
}
