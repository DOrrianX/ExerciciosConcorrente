package ficha3;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ProcessadorDeNotas implements Runnable {
    private RegistroDeNotas registro;
    private String nomeArquivo;
    
    public ProcessadorDeNotas(RegistroDeNotas registro, String nomeArquivo) {
        this.registro = registro;
        this.nomeArquivo = nomeArquivo;
    }
    
    @Override
    public void run() {
        System.out.println("Thread " + Thread.currentThread().getName() + " iniciou: " + nomeArquivo);
        
        try (BufferedReader br = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;
            while ((linha = br.readLine()) != null && !Thread.interrupted()) {
                if (Thread.interrupted()) {
                    System.out.println("Thread " + Thread.currentThread().getName() + " interrompida!");
                    break;
                }
                processarLinha(linha);
                Thread.sleep(100);
            }
            System.out.println("Thread " + Thread.currentThread().getName() + " finalizou: " + nomeArquivo);
        } catch (IOException e) {
            System.err.println("Erro ao ler " + nomeArquivo + ": " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("Thread " + Thread.currentThread().getName() + " interrompida durante sleep!");
            Thread.currentThread().interrupt();
        }
    }
    
    private void processarLinha(String linha) {
        try {
            String[] partes = linha.split(",");
            int id = Integer.parseInt(partes[0].trim().split(":")[1].trim());
            double nota = Double.parseDouble(partes[3].trim().split(":")[1].trim());
            registro.atualizarMedia(id, nota);
        } catch (Exception e) {
            System.err.println("Erro ao processar: " + linha);
        }
    }
}
