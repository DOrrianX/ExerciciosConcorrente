package ficha6;

public class Main {
    public static void main(String[] args) {
        GestorCentroEstagiario gestor = new GestorCentroEstagiario();

        gestor.adicionarComputador(1);
        gestor.adicionarComputador(2);
        gestor.adicionarComputador(3);
        
        try {
            gestor.iniciarComputadores();
            Thread.sleep(1000);
            
            gestor.monitorarEstados();
            Thread.sleep(2000);

            Thread.sleep(3000);
            gestor.monitorarEstados();
            
            for (int ciclo = 1; ciclo <= 3; ciclo++) {
                gestor.liberarParaProximoCiclo();
                Thread.sleep(3000);
                gestor.monitorarEstados();
            }
            
            System.out.println("\nOperando...");
            Thread.sleep(3000);
            
            gestor.encerrarCentro();
            Thread.sleep(1000);

            gestor.monitorarEstados();
            
            System.out.println("\nencerrado.");
        } catch (InterruptedException e) {}
    }
}
