import java.util.*;

public class Main {

    private static int caffePreparati = 0;
    private static int cappucciniFatti = 0;
    final static double ACQUANECESSARIA = 0.03;
    final static double CAFFENECESSARIO = 0.008;
    final static double LATTENECESSARIO = 0.12;
    static int nCaffe=0;
    static int nCappuccini=0;
     static int totale=caffePreparati+cappucciniFatti;
     //proframmi utili
    public static void pausa(int num) {
        try {
            Thread.sleep(num);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
    public static int chiediNumero(String s, Scanner scanner) {
        while (true) {
            System.out.print(s);

            try {
                int r = scanner.nextInt();
                scanner.nextLine(); // consuma il \n
                return r;

            } catch (InputMismatchException e) {
                System.out.println("Devi inserire un numero. Tipo 1,2, 3.. sai?\n");
                scanner.nextLine(); // elimina l'input errato
            }
        }
    }

//caffè o cappuccino
    public static int ordinaAlCameriere(Scanner scanner) {

        int comanda = chiediNumero("""
                Cosa posso offrirvi?
                1 - Caffè
                2 - Cappuccino
                0- niente, grazie
                """, scanner);


        return comanda;


    }
//controlla ingredienti prima di partire, non possioamo fare caffè senza caffè
    public static void controllaPrimaCaffe(int nCaffe, Acqua acqua, Caffe caffe) {
        if (ACQUANECESSARIA * nCaffe > acqua.getQuantitaEffettiva()) {
            System.out.print("devo aggiungere acqua, non è sufficiente\n");
            acqua.aumenta(acqua.massimo - acqua.getQuantitaEffettiva());
            if (ACQUANECESSARIA * nCaffe > acqua.massimo) {
                System.out.print("ancora un attimo devo aggiungere altra acqua...\n");
                pausa(1000);

            }
        }
        if (CAFFENECESSARIO * nCaffe > caffe.getQuantitaEffettiva()) {
            System.out.print("devo aggiungere caffè, non è sufficiente\n");
            caffe.aumenta(caffe.massimo - caffe.getQuantitaEffettiva());

            if (CAFFENECESSARIO * nCaffe > caffe.massimo) {
                System.out.print("ancora un attimo devo aggiungere caffè...\n");
                pausa(2000);
            }

        }
    }

    public static void controllaPrimaCappuccino(int nCappuccini, Acqua acqua, Caffe caffe, Latte latte) {
        if (ACQUANECESSARIA * nCappuccini > acqua.getQuantitaEffettiva()) {
            System.out.print("devo aggiungere acqua, non è sufficiente\n");
            acqua.aumenta(acqua.massimo - acqua.getQuantitaEffettiva());
            if (ACQUANECESSARIA * nCappuccini > acqua.massimo) {
                System.out.print("attendere\n");
                pausa(1000);
            }
            System.out.print("ancora un attimo devo aggiungere acqua... Almeno questa è gratis\n");
            pausa(2000);

        }

        if (CAFFENECESSARIO * nCappuccini > caffe.getQuantitaEffettiva()) {
            System.out.print("devo aggiungere caffè, non è sufficiente\n");
            caffe.aumenta(caffe.massimo - caffe.getQuantitaEffettiva());

            if (CAFFENECESSARIO * nCappuccini > caffe.massimo) {
                System.out.print("attendere, deve aggiungere caffè\n");
                pausa(1000);
                System.out.print("ancora un attimo devo aggiungere altro caffè...Dove l'ho messo ora?\n");
                pausa(2000);
            }

        }
        if (LATTENECESSARIO * nCappuccini > latte.getQuantitaEffettiva()) {
            System.out.print("devo aggiungere latte, non è sufficiente\n");
            latte.aumenta(latte.massimo - latte.getQuantitaEffettiva());

            if (LATTENECESSARIO * nCappuccini > latte.massimo) {
                System.out.print("ancora un attimo, devo aggiungere altro latte... ahia! Scotta! \n");
                pausa(2000);
            }
        }
    }
    public static int chiediZucchero(Scanner scanner) {
        System.out.println("Zucchero?");
        System.out.println("1 - Normale");
        System.out.println("2 - Di canna");
        System.out.println("0 - No");
        String[] frasiUno = {
                "Tieni le bustine, le mani ce l'hai.",
                "Lo zucchero è lì, arrangiati.",
                "Non spargere zucchero ovunque, poi pulisco io.",
                "Mi piaci. Affidabile  e prevedibile"
        };
        String [] frasiDue={"mi son pentito di avertelo chiesto\n",
                "eppure sembravi così normale\n",
                "é il mio programmatore che voleva che chiedessi il tipo di zucchero. Sono finte. Non guardarmi così ",
                "Zucchero di canna? Molto trendy! Hai anche le Balenciaga?\n"
        };
        String[]frasiX={"hai scelto un numero che non esiste come opzione allora ti darò una bustina immaginaria. Riprova!",
                "Non è difficile, prova a contare nella tua testa da 0 a 2. Poi riprovi, con calma",
                        "Traumi con la matematica? Per te allora tre bustine praticamente uguali, dovrai capire tu quale è quella giusta in base a questa equazione: ∫₀^∞ e^(−x²) dx = √π / 2 "};

        int scelta = chiediNumero("Scelta: ", scanner);

        switch (scelta) {
            case 0:
                System.out.println("Ottima scelta: amaro e dignitoso.");
                break;
            case 1:
                System.out.println(frasiUno[(int)(Math.random() * frasiUno.length)]);
                break;
            case 2:
                System.out.println(frasiDue[(int)(Math.random()*frasiDue.length)]);
                break;
            default:
                System.out.println(frasiX[(int)(Math.random() * frasiX.length)]);
        };
        return scelta;
    }
        public static void controllaMacchina (MacchinaDelCaffe m,int caffePreparati, int cappucciniFatti){
            int totale = caffePreparati + cappucciniFatti;


            m.gestisci(m.getLatte());
            m.gestisci(m.getAcqua());
            m.gestisci(m.getCaffe());


            if (totale > 0 && totale % 50 == 0) {
                System.out.println("Temperatura attuale: " + m.getTemperatura());

                if (m.getTemperatura() > 95) {
                    System.out.println("Facciamola raffreddare un pochino...");

                    try {
                        Thread.sleep(3000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }

                    m.setTemperatura(92);
                }
            }
//simulo un'attesa anche se non realistica solo per testare il programma
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            m.setTemperatura(92);
        }


        public static void lavora (MacchinaDelCaffe m, Caffe caffe, Latte latte, Acqua acqua, Scanner scanner) {
            m.accendi();
            System.out.println("Aspettiamo che si scaldi...");
            m.setTemperatura(90);
//simulo un'attesa anche se non realistica solo per testare il programma
            pausa(3000);

            boolean daServire = true;

            while (daServire) {
                int comanda = ordinaAlCameriere(scanner);

                switch (comanda) {
                    case 1:
                        int nCaffe = chiediNumero("Quanti caffè? ", scanner);

                        controllaPrimaCaffe(nCaffe, m.getAcqua(), m.getCaffe());
                        if (nCaffe == 1) {
                            System.out.print("Ho capito: deve usare il bagno?\n");
                            System.out.print("attendere un momento...\n");
                            pausa(1000);
                            m.faiUnCaffe(caffe, acqua);
                            caffePreparati+=1;
                            int scelta=chiediZucchero(scanner);
                            if (scelta==1){
                                System.out.print("Ah, dimenticavo: il bagno è rotto!\n");
                            }
                            else if (scelta==0){
                                System.out.print("comunque lo zucchero è gratis!\n");
                            }
                            System.out.println(nCaffe+" caffè pronto. Prego\n");
                        }

                        else if (nCaffe > 15) {
                            String[]frasiTantiCaffe={
                                    "\"ma che sei pazzo? devi fare nottata? Ma se sembri già un panda con quelle occhiaie!\n",
                                    "Quanti caffè???Ma che ore sono? Io devo chiudere, devo andare al corso di salsa!\n",
                                    "Quanti? Scherzi?Il tuo medico curante lo sa?\n"
                            };
                            //simulo un'attesa anche se non realistica solo per testare il programma
                            System.out.print(frasiTantiCaffe[(int)(Math.random() * frasiTantiCaffe.length)]);
                            int t = 1000 * nCaffe;
                            pausa(t / 4);
                            System.out.println("Preparazione...25%...\n");
                            pausa(t / 2);
                            System.out.println("Preparazione...50%...\n");
                            pausa((t / 4) * 3);
                            System.out.println("Preparazione...75%...\n");
                            caffePreparati += nCaffe;

                                    for (int i = 0; i < nCaffe; i++) {
                                     m.faiUnCaffe(caffe, acqua);

                                     m.setTemperatura(m.getTemperatura() + 0.2 + Math.random() * 0.3);
                                        }
                            System.out.print("Ecco i "+ nCaffe+" caffè. Buon divertimento con la tachicardia!\n");
                            System.out.print("vuoi lo zucch... Ma lascia stare tieni tutta la zuccheriera\n");
                        }
                        else {
                            //simulo un'attesa anche se non realistica solo per testare il programma
                            System.out.println("ma li paghi tutti tu?");

                            int t = 1000 * nCaffe;
                            pausa(t / 4);
                            System.out.println("Preparazione...25%...\n");
                            pausa(t / 2);
                            System.out.println("Preparazione...50%...\n");
                            pausa((t / 4) * 3);
                            System.out.println("Preparazione...75%...\n");
                            caffePreparati += nCaffe;
                            System.out.print("pronti!!\n");
                            for (int i = 0; i < nCaffe; i++) {
                                m.faiUnCaffe(caffe, acqua);


                                m.setTemperatura(m.getTemperatura() + 0.2 + Math.random() * 0.3);
                            }
                            //chiediZucchero(scanner);
                            String[]zuccheroZero={
                                    "Quanta amarezza! Però almeno non ti sbagli con le bustine\n",
                                    "Li bevi tutti tu senza zucchero o siete una setta?"
                            };
                            if (chiediZucchero(scanner) == 0) {
                                System.out.print(zuccheroZero[(int)(Math.random()*zuccheroZero.length)]);
                            }

                            else{
                        System.out.print("ora voglio vedere se ti ricordi a chi dare le bustine giuste\n");
                            }
                }


                            System.out.println();
                            System.out.println("e tintato ho già fatto "+caffePreparati+"e sono le 8 di mattina\n");
                            break;

                            case 2:

                                int nCappuccini = chiediNumero("Quanti cappuccini?\n ", scanner);



                                controllaPrimaCappuccino(nCappuccini, m.getAcqua(), m.getCaffe(), m.getLatte());
                                if (nCappuccini == 1) {
                                    System.out.print("attendere un momento...\n");
                                    pausa(1000);
                                    m.faiUnCapuccino(caffe, acqua, latte);
                                    cappucciniFatti +=1;
                                    System.out.print("Pronto!!\n");
                                    chiediZucchero(scanner);
                                } else if (nCappuccini > 15) {
                                    String[]fTCap={"Tanto ho sempre desidetrato un animale doemstico\n",
                                            "ok, fammi segnare... comprare: caffè, zuccehero, una mucca...\n",
                                          "Ma li bevi tutti tu o li porti fuori? Vuoi che prenda anche un   asino da traino?\n"

                                    };
                                    //simulo un'attesa anche se non realistica solo per testare il programma
                                    System.out.print("Cosaa? Quanti?? "+nCappuccini
                                            +"? non c'è problema per il latte compriamo una mucca\n");
                                    System.out.print(fTCap[(int)(Math.random()*fTCap.length)]);

                                    int t = 1000 * nCappuccini;
                                    pausa(t / 4);
                                    System.out.println("Preparazione...25%...\n");
                                    pausa(t / 2);
                                    System.out.println("Preparazione...50%...\n");
                                    pausa((t / 4 )* 3);
                                    System.out.println("Preparazione...75%...\n");
                                    System.out.println("la mucca è svenuta");
                                    cappucciniFatti += nCappuccini;
                                    for (int i = 0; i < nCappuccini; i++) {
                                        m.faiUnCapuccino(caffe, acqua, latte);

                                        m.setTemperatura(m.getTemperatura() + 0.2 + Math.random() * 0.3);
                                    }
                                    chiediZucchero(scanner);
                                    System.out.print("ah, lo zucchero è quasi finito. lo berrete amaro, come la mia vita\n");
                                }
                                else{
                                    //simulo un'attesa anche se non realistica solo per testare il programma
                                    System.out.print("Quanti? certo che il mio programmatore poteva fare una biblioteca come tutti eh! Ma vedi sti clienti!\n");

                                    int t = 1000 * nCappuccini;
                                    pausa(t / 4);
                                    System.out.println("Preparazione...25%...\n");
                                    pausa(t / 2);
                                    System.out.println("Preparazione...50%...\n");
                                    pausa(t / 4 * 3);
                                    System.out.println("Preparazione...75%...\n");
                                    cappucciniFatti += nCappuccini;
                                    for (int i = 0; i < nCappuccini; i++) {
                                        m.faiUnCapuccino(caffe, acqua, latte);

                                        m.setTemperatura(m.getTemperatura() + 0.2 + Math.random() * 0.3);
                                    }
                                    chiediZucchero(scanner);
                                }


                                    System.out.println(nCappuccini+" cappuccini pronti. Prego\n");
                                    System.out.println();
                                    //System.out.println(cappucciniFatti);
                                    //System.out.println("latte: " + latte.getQuantitaEffettiva() + "," + "acqua: " + acqua.getQuantitaEffettiva() + "," + "caffè. " + caffe.getQuantitaEffettiva());

                                    break;

                                    case 0:
                                        System.out.println("Grazie e arrivederci! Vada pure alla cassa, ora mi diverto io!\n");
                                        daServire = false;
                                        break;

                                    default:
                                        System.out.println("Non ho capito. sai contare? I numeri?? Riprova.");
                                }
                        }

                        System.out.println("che fatica... ho già preparato "+totale+"tra caffè e capuccini, gli umani dovrebbero prendersi una cameriere robot... Ah già, sono io :-(");
                        if (totale > 0 && totale % 50 == 0) {
                            System.out.println("Temperatura attuale: " + m.getTemperatura());

                            if (m.getTemperatura() > 95) {
                                System.out.println("Facciamola raffreddare un pochino... Magari mi calmo anche io..\n");
//simulo un'attesa anche se non realistica solo per testare il programma
                                System.out.println("macchina in raffreddamento...\n");
                                pausa(2000);

                                m.setTemperatura(92);
                            }
                        }
                }



        public static void main (String[]args){
            Scanner scanner = new Scanner(System.in);


            MacchinaDelCaffe m = new MacchinaDelCaffe(1234);

            lavora(m, m.getCaffe(), m.getLatte(), m.getAcqua(), scanner);
            int totaleFatti = cappucciniFatti + caffePreparati;

            if ((totaleFatti) > 100) {

                System.out.println("Controllo pressione, tempi di estrazione e temperatura: "
                        + m.getPressione() + ", " + m.getTempoEstrazione() + "e" + m.getTemperatura());
                System.out.print("\ndovrebbero essere:\n pressione a  9 \ne tempi di estrazione tra i 20 e i 30. Speriamao bene!");
                if (m.getTemperatura() > 30) {
                    System.out.print("fai raffreddare... attendi, che non ne può più nemmeno la macchina");

pausa(2000);
                }
            }


            System.out.println("\nPulire macchina! Venite a pulire macchina!! ma chi chiamo? ci sono solo io...\n");
        pausa (2000);
            controllaMacchina(m, caffePreparati, cappucciniFatti);
            m.spegni();
            m.setTemperatura(0);

            scanner.close();
            System.out.print("""
                    ***************\n
                    ++++++CASSA++++\n
                    ***************\n
                    """);
            double spesa = caffePreparati * 1.5 + cappucciniFatti * 2;
            System.out.println("lei ha ordinato " + caffePreparati + " caffè e " + cappucciniFatti + " capuccini, quindi mi deve " +
                    "\n" + spesa);
            System.out.print("non mi guardi così, i conti sono giusti...");
            System.out.print("Ecco! Sta a vedere che qualche beta tester mi ha rotto  il programma! :-(  \n");
        }
    }