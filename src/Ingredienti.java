public class Ingredienti {
double massimo;
double minimo;
double quantitaEffettiva;
    private String nome;
    //costruttore
    public Ingredienti(String nome, double minimo, double massimo, double quantitaEffettiva) {
        this.nome = nome;
        this.minimo = minimo;
        this.massimo = massimo;
        this.quantitaEffettiva = quantitaEffettiva;
    }


//controlla il minimo
    public boolean livelloSufficiente() {
    return quantitaEffettiva >= minimo;
}
//controlla il massimo
    public boolean livelloNonEccessivo() {
        return quantitaEffettiva <=massimo;
    }
    //elimina quantità
    public double quantoManca() {

        return massimo - quantitaEffettiva;

    }


public double riduci(double quantita) {
quantitaEffettiva=quantitaEffettiva-quantita;
return quantitaEffettiva;}
  //affiunge quantità
    public double aumenta(double quantita) {
        quantitaEffettiva=quantitaEffettiva+quantita;
        return quantitaEffettiva;}
//aggiunge e toglie quantità dopo contollo livelli




    public String getNome() {
        return nome;
    }






    public void setNome(String nome) {
        this.nome = nome;
    }


    public Ingredienti(double quantitaEffettiva) {
        this.quantitaEffettiva = quantitaEffettiva;
    }

    public double getMassimo() {
        return massimo;
    }

    public void setMassimo(double massimo) {
        this.massimo = massimo;
    }

    public double getMinimo() {
        return minimo;
    }

    public void setMinimo(double minimo) {
        this.minimo = minimo;
    }

    public double getQuantitaEffettiva() {
        return quantitaEffettiva;
    }

    public void setQuantitaEffettiva(double quantitaEffettiva) {
        this.quantitaEffettiva = quantitaEffettiva;
    }
    public void stampaStato() {
        System.out.println(nome + ": " + quantitaEffettiva + "/" + massimo);
    }

    @Override
    public String toString() {
        return "Ingredienti{" +
                "nome=" + nome +
                ", minimo=" + minimo +
                ", quantitaEffettiva=" + quantitaEffettiva +
                ", massimo='" + massimo + '\'' +
                '}';
    }
}