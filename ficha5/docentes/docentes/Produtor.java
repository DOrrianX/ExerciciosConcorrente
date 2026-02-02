package ficha5.docentes.docentes;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;

public class Produtor implements Runnable {
    private List<String> buffer;
    private File ficheiro;
    private static final int CAPACIDADE_MAXIMA = 100;

    public Produtor(List<String> buffer, File ficheiro) {
        this.buffer = buffer;
        this.ficheiro = ficheiro;
    }

    @Override
    public void run() {
        try (BufferedReader br = new BufferedReader(new FileReader(ficheiro))) {
            String linha;

            System.out.println("Produtor iniciou leitura do ficheiro: " + ficheiro.getName());

            while ((linha = br.readLine()) != null) {
                synchronized (buffer) {
                    while (buffer.size() >= CAPACIDADE_MAXIMA) {
                        try {
                            System.out.println("Buffer cheio! Produtor aguardando...");
                            buffer.wait();
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return;
                        }
                    }
                    String linhaComFonte = ficheiro.getName() + ": " + linha;

                    buffer.add(linhaComFonte);

                    buffer.notifyAll();
                }
            }

            System.out.println("Produtor finalizou leitura do ficheiro: " + ficheiro.getName());

        } catch (IOException e) {
            System.err.println("Erro ao ler ficheiro.");
        }
    }
}
