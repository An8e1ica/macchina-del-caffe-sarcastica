public class Acqua extends Ingredienti {

    private static final double MASSIMO= 1.5;
    private static final double MINIMO =0.2;
    public Acqua(double quantitaEffettiva) {
        super("Acqua",MINIMO,MASSIMO, quantitaEffettiva);
    }
}