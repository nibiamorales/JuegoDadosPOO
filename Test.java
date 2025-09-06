import java.util.ArrayList;
import java.util.Random;

public class Test {
    public static void main(String[] args){
        
        ArrayList<Dado> misDados = new ArrayList<>();
        Random rmd = new Random();

        for (int i = 0; i < 5; i++) {
            misDados.add(new Dado(6));
        }
        for (Dado d : misDados) {
            System.out.println(d);
        }

        System.out.println("Juego de Dados");
        // prueba 2
        JuegoDadoGrafico juego = new JuegoDadoGrafico();
        juego.jugar();
    }
}
