package ficha3;

import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE PROCESSAMENTO DE NOTAS ===\n");
        
        RegistroDeNotas registro = new RegistroDeNotas();
        
        Thread thread1 = new Thread(new ProcessadorDeNotas(registro, "/home/dorrian/Desktop/code/java/inteli/src/ficha3/notas1.txt"), "Thread-Notas1");
        Thread thread2 = new Thread(new ProcessadorDeNotas(registro, "/home/dorrian/Desktop/code/java/inteli/src/ficha3/notas2.txt"), "Thread-Notas2");
        Thread thread3 = new Thread(new ProcessadorDeNotas(registro, "/home/dorrian/Desktop/code/java/inteli/src/ficha3/notas3.txt"), "Thread-Notas3");

        thread1.start();
        thread2.start();
        thread3.start();
        
        try {
            Thread.sleep(10000);

            thread1.interrupt();
            thread2.interrupt();
            thread3.interrupt();

            System.out.println("Aguardando finalização...\n");
            thread1.join();
            thread2.join();
            thread3.join();
            
            exibirMediasFinais(registro);
        } catch (InterruptedException e) {}
        
        System.out.println("\nSistema encerrado.");
    }
    
    private static void exibirMediasFinais(RegistroDeNotas registro) {
        System.out.println("\nMedias finais");
        System.out.println("ID\tMédia");
        
        Map<Integer, Double> medias = registro.getMediasFinais();
        medias.entrySet().stream()
            .sorted(Map.Entry.comparingByKey())
            .forEach(entry -> System.out.printf("%d\t%.2f%n", entry.getKey(), entry.getValue()));
        
        System.out.println("\nTotal de alunos: " + medias.size());
    }
}
