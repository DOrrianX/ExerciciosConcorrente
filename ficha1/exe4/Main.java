package ficha1.exe4;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> linhas = new ArrayList<>();

        Thread t1 = new Thread(new LeitorDeLog(linhas,"src/ficha1/exe4/log1.txt"));
        Thread t2 = new Thread(new LeitorDeLog(linhas,"src/ficha1/exe4/log2.txt"));
        Thread t3 = new Thread(new LeitorDeLog(linhas,"src/ficha1/exe4/log3.txt" ));

        t1.start();
        t2.start();
        t3.start();

        try {t1.join();} catch (InterruptedException e) {}
        try {t2.join();} catch (InterruptedException e) {}
        try {t3.join();} catch (InterruptedException e) {}

        System.out.println(linhas.size());

    }
    
}
