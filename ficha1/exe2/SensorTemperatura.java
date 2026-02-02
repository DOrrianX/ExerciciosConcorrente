package ficha1.exe2;

import java.util.Random;

public class SensorTemperatura{
    
 
    public double genTemp(){
        double value = new Random().nextDouble(15.0, 35.0);
        return value;

    }

    
}
