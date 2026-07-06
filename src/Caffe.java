


    public class Caffe extends Ingredienti {

        private static final double MASSIMO= 1;
        private static final double MINIMO =0.2;
        public Caffe(double quantitaEffettiva) {
            super("Caffè",MINIMO, MASSIMO,quantitaEffettiva);
        }
    }