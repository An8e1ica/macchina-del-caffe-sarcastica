
    public class Latte extends Ingredienti {
        private static final double MINIMO = 0.2;
        private static final double MASSIMO = 5.0;

        public Latte(double quantitaEffettiva) {
            super("Latte", MINIMO, MASSIMO, quantitaEffettiva);
        }
    }

