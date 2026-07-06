public class MacchinaDelCaffe {
  public static final double PRESSIONE=9;

  public static final double TACQUAMAX=95;
    public static final double TACQUAMIN=90;
   public static final double TEMPOEMAX=30;
    public static final double TEMPOEMIN=20;
int numeroSerie;
double temperatura;
double pressione;
double tempoEstrazione;

private Acqua acqua;
private Latte  latte;
private Caffe caffe;
//costruttore
    public MacchinaDelCaffe(int numeroSerie) {
        this.numeroSerie=numeroSerie;
        this.acqua = new Acqua(1.5);
        this.latte = new Latte(5.0);
        this.caffe = new Caffe(1.0);
        this.temperatura=temperatura;
        this.pressione=pressione;
        this. tempoEstrazione=tempoEstrazione;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }

    public double getPressione() {
        return pressione;
    }

    public void setPressione(double pressione) {
        this.pressione = pressione;
    }

    public double getTempoEstrazione() {
        return tempoEstrazione;
    }

    public void setTempoEstrazione(double tempoEstrazione) {
        this.tempoEstrazione = tempoEstrazione;
    }

    public int getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(int numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public Acqua getAcqua() {
        return acqua;
    }

    public void setAcqua(Acqua acqua) {
        this.acqua = acqua;
    }

    public Latte getLatte() {
        return latte;
    }

    public void setLatte(Latte latte) {
        this.latte = latte;
    }

    public Caffe getCaffe() {
        return caffe;
    }

    public void setCaffe(Caffe caffe) {
        this.caffe = caffe;
    }
//controlla ingredienti
    public void gestisci(Ingredienti ingrediente) {
        double daAggiungere = ingrediente.quantoManca();
        if (ingrediente.livelloSufficiente()==false) {
            ingrediente.aumenta(daAggiungere);
            System.out.print ("ho dovuto aumentare ingrediente: "+ingrediente.getNome()+"\n");

        } else if (ingrediente.livelloNonEccessivo()==false) {
            ingrediente.riduci(0.2);
            System.out.print ("ho dovuto ridurre ingrediente: "+ ingrediente.getNome()+ "\n");

        } else {
            System.out.println("I livelli di " + ingrediente.getNome() + " sono a posto.");
        }
    }
    //fai un caffè e calcola prelevamento caffè e acqua
    public void faiUnCaffe(Caffe caffe , Acqua acqua){
        caffe.setQuantitaEffettiva(caffe.getQuantitaEffettiva() -0.008);
        acqua.setQuantitaEffettiva( acqua.getQuantitaEffettiva()-0.03);

    }
    //fai capuccino e calcola prelievo di caffè acqau e latte
    public void  faiUnCapuccino(Caffe caffe , Acqua acqua, Latte latte){
        caffe.setQuantitaEffettiva(caffe.getQuantitaEffettiva() -0.008);
        acqua.setQuantitaEffettiva( acqua.getQuantitaEffettiva()-0.03);
        latte.setQuantitaEffettiva(latte.getQuantitaEffettiva()-0.12);

    }
    public void accendi(){
        System.out.print("la macchina è accesa\n");
    }

    public void spegni(){
        System.out.print("la macchina è spenta. Evviva il tai chi!\n");
    }
    }

