package ficha3;

import java.util.HashMap;
import java.util.Map;

public class RegistroDeNotas {
    private Map<Integer, SomatorioNotas> medias;
    
    public RegistroDeNotas() {
        this.medias = new HashMap<>();
    }
    
    public synchronized void atualizarMedia(int id, double novaNota) {
        if (!medias.containsKey(id)) {
            medias.put(id, new SomatorioNotas());
        }
        
        SomatorioNotas somatorio = medias.get(id);
        somatorio.adicionarNota(novaNota);
        
        double mediaAtual = somatorio.calcularMedia();
        System.out.println("Aluno ID " + id + " - Nova nota: " + novaNota + 
                           " | Média: " + String.format("%.2f", mediaAtual) +
                           " | Total: " + somatorio.getQuantidade());
    }
    
    public synchronized Map<Integer, Double> getMediasFinais() {
        Map<Integer, Double> mediasFinais = new HashMap<>();
        for (Map.Entry<Integer, SomatorioNotas> entry : medias.entrySet()) {
            mediasFinais.put(entry.getKey(), entry.getValue().calcularMedia());
        }
        return mediasFinais;
    }
    
    private static class SomatorioNotas {
        private double soma;
        private int quantidade;
        
        public SomatorioNotas() {
            this.soma = 0.0;
            this.quantidade = 0;
        }
        
        public void adicionarNota(double nota) {
            this.soma += nota;
            this.quantidade++;
        }
        
        public double calcularMedia() {
            return quantidade > 0 ? soma / quantidade : 0.0;
        }
        
        public int getQuantidade() {
            return quantidade;
        }
    }
}
