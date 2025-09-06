import java.util.Random;

public class Dado
{
    private int caras;         
    private int  caraActual;    
    private Random rand;         

    public Dado(int cantidadCaras){
    if (cantidadCaras < 2) {
        System.out.println("Cantidad invalida, se usara 6 por defecto");
        this.caras = 6;
    } else {
        this.caras = cantidadCaras;
    }
    rand = new Random();
    lanzar();
}


    //Lanza el dado, genera u  num aleat entre 1 y 6
    public void lanzar() {
        caraActual = 1 + rand.nextInt(caras);
    }


   
    public int getCaraActual(){
        return caraActual;
    }

    public int getCaras() {
        return caras;
    }

    public String toString() {
        return "Dado de " + caras + " caras " + caraActual;
    }
    
    
}
