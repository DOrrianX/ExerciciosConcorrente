package ficha1.exe2;

import java.util.ArrayList;


public class Alert implements Runnable{
    ArrayList<Double> temperaturas = new ArrayList<>();

    SensorTemperatura s1 = new SensorTemperatura();

    @Override
    public void run(){
        int limit = 0;
        while (limit < 15){
            limit += 1;

            double temp = s1.genTemp();

            temperaturas.add(temp);

            System.out.println("Leitura"+limit+": "+temp +" ºC");
            
            if (temp > 30.0){

                System.out.println("Temperatura muito elevada!");
                Thread.interrupted();
                limit = 15;
            }
        

            try{Thread.sleep(1000);}catch(InterruptedException e){
            }
        }
        

    }
}
