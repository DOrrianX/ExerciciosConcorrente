package ficha2;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Estoque e = new Estoque(10);

        Thread c1 = new Thread(new Cliente(e,"1"));
        Thread c2 = new Thread(new Cliente(e,"2"));
        Thread c3 = new Thread(new Cliente(e,"3"));
        Thread c4 = new Thread(new Cliente(e,"4"));
        Thread c5 = new Thread(new Cliente(e,"5"));
        Thread c6 = new Thread(new Cliente(e,"6"));
        Thread c7 = new Thread(new Cliente(e,"7"));
        Thread c8 = new Thread(new Cliente(e,"8"));
        Thread c9 = new Thread(new Cliente(e,"9"));
        Thread c10 = new Thread(new Cliente(e,"10"));
        Thread c11 = new Thread(new Cliente(e,"11"));
        Thread c12 = new Thread(new Cliente(e,"12"));
        Thread c13 = new Thread(new Cliente(e,"13"));
        Thread c14 = new Thread(new Cliente(e,"14"));
        Thread c15 = new Thread(new Cliente(e,"15"));

        c1.start();
        Thread.currentThread().sleep(1000);
        c2.start();
        Thread.currentThread().sleep(1000);
        c3.start();
        Thread.currentThread().sleep(1000);
        c4.start();
        Thread.currentThread().sleep(1000);
        c5.start();
        Thread.currentThread().sleep(1000);
        c6.start();
        Thread.currentThread().sleep(1000);
        c7.start();
        Thread.currentThread().sleep(1000);
        c8.start();
        Thread.currentThread().sleep(1000);
        c9.start();
        Thread.currentThread().sleep(1000);
        c10.start();
        Thread.currentThread().sleep(1000);
        c11.start();
        Thread.currentThread().sleep(1000);
        c12.start();
        Thread.currentThread().sleep(1000);
        c13.start();
        Thread.currentThread().sleep(1000);
        c14.start();
        Thread.currentThread().sleep(1000);
        c15.start();
        Thread.currentThread().sleep(1000);

        c1.join();
        c2.join();
        c3.join();
        c4.join();
        c5.join();
        c6.join();
        c7.join();
        c8.join();
        c9.join();
        c10.join();
        c11.join();
        c12.join();
        c13.join();
        c14.join();
        c15.join();

        int restoEstoque=e.getQuant();
        System.out.println("Estoque: "+restoEstoque);
    }

}
