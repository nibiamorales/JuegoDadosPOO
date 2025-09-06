public class DadoGrafico {

    private Square cuerpo;

    // Índices de los 7 puntos que sí se usan en los patrones 1..6
    private static final int puntoArribaIzquierda = 0;
    private static final int puntoArribaDerecha   = 1;
    private static final int puntoMedioIzquierda  = 2;
    private static final int puntoCentro          = 3;
    private static final int puntoMedioDerecha    = 4;
    private static final int puntoAbajoIzquierda  = 5;
    private static final int puntoAbajoDerecha    = 6;

    private Circle[] puntos = new Circle[7];
    private boolean visible = false;


    public DadoGrafico(int x, int y, int size, String color) {
        cuerpo = new Square();
        cuerpo.changeColor(color);
        cuerpo.changeSize(size);
        
        // Square (310,120)
        cuerpo.moveHorizontal(x - 310);
        cuerpo.moveVertical(y - 120);
        
        int diametro = Math.max(6, size / 6); // diámetro del punto
        int margen   = Math.max(4, size / 8); // margen interno

        int colIzq   = x + margen;
        int colCentro= x + size / 2 - diametro / 2;
        int colDer   = x + size - margen - diametro;

        int filaArr  = y + margen;
        int filaMed  = y + size / 2 - diametro / 2;
        int filaAb   = y + size - margen - diametro;

        //coordenadas por indice
        int[] xs = { colIzq,colDer, colIzq, colCentro, colDer, colIzq, colDer };
        int[] ys = { filaArr, filaArr, filaMed,filaMed, filaMed, filaAb, filaAb };


        for (int i = 0; i < puntos.length; i++) {
            Circle c = new Circle();
            c.changeColor("black");
            c.changeSize(diametro);
            
            //(230,90) 
            c.moveHorizontal(xs[i] - 230);
            c.moveVertical(ys[i] - 90);
            c.makeInvisible();
            puntos[i] = c;
        }
    }

    // hace visible el dado, los puntos se encienden según el valor actual
    public void makeVisible() {
        if (visible) return;
        cuerpo.makeVisible();
        visible = true;
    }

    // oculta el dado y puntos
    public void makeInvisible() {
        if (!visible) return;
        for (Circle c : puntos) c.makeInvisible();
        cuerpo.makeInvisible();
        visible = false;
    }

    public void setValor(int valor) {
        if (valor < 1 || valor > 6) return;
        
        for (Circle c : puntos) c.makeInvisible();

        switch (valor) {
            case 1 -> {
                puntos[puntoCentro].makeVisible();
            }
            case 2 -> {
                puntos[puntoArribaIzquierda].makeVisible();
                puntos[puntoAbajoDerecha].makeVisible();
            }
            case 3 -> {
                puntos[puntoArribaIzquierda].makeVisible();
                puntos[puntoCentro].makeVisible();
                puntos[puntoAbajoDerecha].makeVisible();
            }
            case 4 -> {
                puntos[puntoArribaIzquierda].makeVisible();
                puntos[puntoArribaDerecha].makeVisible();
                puntos[puntoAbajoIzquierda].makeVisible();
                puntos[puntoAbajoDerecha].makeVisible();
            }
            case 5 -> {
                puntos[puntoArribaIzquierda].makeVisible();
                puntos[puntoArribaDerecha].makeVisible();
                puntos[puntoCentro].makeVisible();
                puntos[puntoAbajoIzquierda].makeVisible();
                puntos[puntoAbajoDerecha].makeVisible();
            }
            case 6 -> {
                puntos[puntoArribaIzquierda].makeVisible();
                puntos[puntoMedioIzquierda].makeVisible();
                puntos[puntoAbajoIzquierda].makeVisible();
                puntos[puntoArribaDerecha].makeVisible();
                puntos[puntoMedioDerecha].makeVisible();
                puntos[puntoAbajoDerecha].makeVisible();
            }
        }
    }
    
    public void lanzarYMostrar(Dado d) {
        d.lanzar();
        if (!visible) makeVisible();
        setValor(d.getCaraActual());
    }
}
