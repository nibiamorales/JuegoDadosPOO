public class JuegoDadoGrafico{
    private Dado d1, d2, d3;
    private DadoGrafico g1, g2, g3;

    public JuegoDadoGrafico(){
        d1 = new Dado(6);
        d2 = new Dado(6);
        d3 = new Dado(6);
        
        g1 = new DadoGrafico(60,  80, 70, "green");
        g2 = new DadoGrafico(160, 80, 70, "green");
        g3 = new DadoGrafico(260, 80, 70, "green");
        mostrar();
    }

    public void mostrar() {
        g1.makeVisible();
        g2.makeVisible();
        g3.makeVisible();
    }

    public void lanzar3Dados() {
        d1.lanzar(); d2.lanzar(); d3.lanzar();
    }
    public int suma3Dados() {
        return d1.getCaraActual() + d2.getCaraActual() + d3.getCaraActual();
    }
    public boolean sonLos3Iguales() {
        return d1.getCaraActual() == d2.getCaraActual() &&
               d1.getCaraActual() == d3.getCaraActual();
    }
    public boolean ganador() {
        return (suma3Dados() > 14) || sonLos3Iguales();
    }

    
    public void jugar(){
        lanzar3Dados();
        g1.setValor(d1.getCaraActual());
        g2.setValor(d2.getCaraActual());
        g3.setValor(d3.getCaraActual());

        System.out.println("Dado 1: " +d1.getCaraActual());
        System.out.println("Dado 2: " +d2.getCaraActual());
        System.out.println("Dado 3: " + d3.getCaraActual());
        System.out.println("La suma es: " + suma3Dados());
        String resultado = ganador() ? "Felicidades, ganaste!" : "Has perdido";
        System.out.println(resultado);
    }
}
