package ficha4;

public class Main {
    public static void main(String[] args) {
        FilaDePedidos fila = new FilaDePedidos(6);

        Thread coz1 = new Thread(new Cozinheiro(fila, "Cozinheiro-1"), "Cozinheiro-1");
        Thread coz2 = new Thread(new Cozinheiro(fila, "Cozinheiro-2"), "Cozinheiro-2");
        Thread coz3 = new Thread(new Cozinheiro(fila, "Cozinheiro-3"), "Cozinheiro-3");
        Thread gar1 = new Thread(new Garcom(fila, "Garçom-1"), "Garçom-1");
        Thread gar2 = new Thread(new Garcom(fila, "Garçom-2"), "Garçom-2");

        System.out.println("\nIniciando restaurante...\n");
        coz1.start();
        coz2.start();
        coz3.start();
        gar1.start();
        gar2.start();

        try {
            Thread.sleep(15000);

            System.out.println("\nEncerrando");
            coz1.interrupt();
            coz2.interrupt();
            coz3.interrupt();
            gar1.interrupt();
            gar2.interrupt();

            coz1.join();
            coz2.join();
            coz3.join();
            gar1.join();
            gar2.join();

            System.out.println("\nEncerrando");
            System.out.println("Pratos na fila: " + fila.getTamanho());
        } catch (InterruptedException e) {}
    }
}
