package ficha5.docentes.docentes;

import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> linhas = new ArrayList<>();

        // Reseta o estado do Consumidor
        Consumidor.resetarEstado();

        Scanner s = new Scanner(System.in);
        System.out.println("Digite o nome do docente a pesquisar:");
        String userName = s.nextLine();
        System.out.println("Procurando por: " + userName);
        System.out.println("----------------------------------------\n");

        File pasta = new File("/home/dorrian/Desktop/code/java/inteli/src/ficha5/docentes/docentes");

        // Verifica se a pasta existe
        if (!pasta.exists() || !pasta.isDirectory()) {
            System.err.println("Erro: Pasta não encontrada!");
            return;
        }

        File[] lista = pasta.listFiles();

        if (lista == null || lista.length == 0) {
            System.err.println("Erro: Nenhum ficheiro encontrado na pasta!");
            return;
        }

        // Conta quantos ficheiros válidos existem
        int numFicheiros = 0;
        for (File ficha : lista) {
            if (ficha.isFile()) {
                numFicheiros++;
            }
        }

        Consumidor.incrementarProdutores();
        System.out.println("Encontrados " + numFicheiros + " ficheiros para processar\n");

        // Cria e inicia threads produtoras
        List<Thread> produtores = new ArrayList<>();
        for (File ficha : lista) {
            if (ficha.isFile()) {
                Thread produtorThread = new Thread(new Produtor(linhas, ficha));
                produtorThread.setName("Produtor-" + ficha.getName());
                produtores.add(produtorThread);
                produtorThread.start();
            }
        }

        // Cria e inicia threads consumidoras
        Thread[] consumidores = new Thread[4];
        for (int i = 0; i < 4; i++) {
            consumidores[i] = new Thread(new Consumidor(linhas, userName));
            consumidores[i].setName("Consumidor-" + (i + 1));
            consumidores[i].start();
        }

        // Aguarda produtores terminarem
        for (Thread produtor : produtores) {
            try {
                produtor.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        Consumidor.decrementarProdutores();

        // Aguarda consumidores terminarem
        for (Thread consumidor : consumidores) {
            try {
                consumidor.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("\n----------------------------------------");
        System.out.println("Pesquisa finalizada!");
        s.close();
    }
}
