package ficha1.exe4;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.List;
import java.io.IOException;

public class LeitorDeLog implements Runnable {
    private  List<String> totalLinhas;
    private  String cam;

    public LeitorDeLog(List<String> lines, String cam) {
        this.totalLinhas = lines;
        this.cam = cam;
    }

    @Override
    public void run(){
        try (BufferedReader br = new BufferedReader(new FileReader(cam))) {
            String linha;

            while ((linha = br.readLine()) != null) {

                totalLinhas.add(linha);
                System.out.println(cam + ":  " + linha);
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {}
            }
        }catch(IOException e){
            e.printStackTrace();
        }
        

    }
    
}
