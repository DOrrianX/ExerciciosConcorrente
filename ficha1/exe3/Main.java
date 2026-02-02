package ficha1.exe3;

public class Main {
    public static void main(String[] args) {
        Mensagem m1=new Mensagem("Arsénio", "Voçê", "mensagem de reunião...");
        Mensagem m2=new Mensagem("Gisele", "Voçê", "Atividade na comunidade...");
        Mensagem m3=new Mensagem("Onorio", "Voçê", "Convite de aniversário...");

        Thread t1=new Thread(new ChatNotifier(m1, 2));
        Thread t2=new Thread(new ChatNotifier(m2, 3));
        Thread t3=new Thread(new ChatNotifier(m3, 1));
        
        t1.start();
        try{t1.join();}catch(InterruptedException e){}

        t2.start();
        try{t2.join();}catch(InterruptedException e){}
        
        t3.start();
        try{t3.join();}catch(InterruptedException e){}

        
        

        System.out.println("Todas as mensagens foram enviadas.");
        }
    
}
