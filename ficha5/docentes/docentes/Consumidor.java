package ficha5.docentes.docentes;

import java.util.List;

public class Consumidor implements Runnable {
    private List<String> buffer;
    private String nomeDocente;
    private static volatile boolean encontrado = false;
    private static volatile int produtoresAtivos = 0;

    public Consumidor(List<String> buffer, String nomeDocente) {
        this.buffer = buffer;
        this.nomeDocente = nomeDocente;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        System.out.println(threadName + " iniciou busca por: " + nomeDocente);

        while (!encontrado) {
            synchronized (buffer) {
                while (buffer.isEmpty() && !encontrado) {
                    try {
                        buffer.wait(1000);
                        if (buffer.isEmpty() && produtoresAtivos == 0) {
                            return;
                        }
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }

                if (encontrado) {
                    return;
                }

                if (!buffer.isEmpty()) {
                    String linha = buffer.remove(0);

                     buffer.notifyAll();

                     if (processarLinha(linha, threadName)) {
                        encontrado = true;
                        buffer.notifyAll();
                        return;
                    }
                }
            }
        }
    }

    private boolean processarLinha(String linha, String threadName) {
        if (linha.toLowerCase().contains(nomeDocente.toLowerCase())) {
            System.out.println(threadName + " encontrou: " + linha);
            return true;
        }
        return false;
    }

    public static void incrementarProdutores() {
        produtoresAtivos++;
    }

    public static void decrementarProdutores() {
        produtoresAtivos--;
    }

    public static void resetarEstado() {
        encontrado = false;
        produtoresAtivos = 0;
    }
}
