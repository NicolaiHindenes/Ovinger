package oving7;
import java.util.Scanner;

class Tekstbehandling {
    private String tekst;

    //konstruktør
    public Tekstbehandling(String tekst){
        this.tekst = tekst;
    }

    //henter teksten slik den er
    public String hentTekst(){
        return tekst;
    }

    //gjør teksten om til store bokstaver
    public String hentTekstStor(){
        return tekst.toUpperCase();
    }

    //finner antall ord i teksten
    public int finnAntallOrd(){
        String[] ord = tekst.split(" ");
        return ord.length;
    }

    //finner gjennomsnittlig ordlengde i teksten
    public double finnGjennomsnittligOrdlengde(){
        String[] ord = tekst.split(" ");
        int sumLengde = 0;
        for (String o : ord) {
            sumLengde += o.length();
        }
        return (double) sumLengde / ord.length;
    }

    //finner gjennomsnittlig antall ord per priode i teksten
    public double finnGjennomsnittligOrdPerPeriode(){
        String[] perioder = tekst.split("[.!?:]+");
        int antallOrd = finnAntallOrd();
        return (double) antallOrd /perioder.length;
    }

    //erstatt et ord med et annet
    public void erstattOrd(String gammeltOrd, String nyttOrd){
        String[] ord = tekst.split(" ");
        for (int i = 0; i < ord.length; i++) {
             if (ord[i].equals(gammeltOrd)) {
                ord[i] = nyttOrd;
            }
        }
        tekst = String.join(" ", ord);
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("\nSkriv inn en tekst:");
            String input = scanner.nextLine();
            Tekstbehandling behandler = new Tekstbehandling(input);

            System.out.println("Antall ord: " + behandler.finnAntallOrd());
            System.out.printf("Gjennomsnittlig ordlengde: %.2f\n", behandler.finnGjennomsnittligOrdlengde());
            System.out.printf("Gjennomsnittlig antall ord per periode: %.2f\n", behandler.finnGjennomsnittligOrdPerPeriode());

            System.out.println("\nHvilket ord vil du erstatte?");
            String gammeltOrd = scanner.nextLine();
            System.out.println("\nHvilket ord vil du erstatte det med?");
            String nyttOrd = scanner.nextLine();

            behandler.erstattOrd(gammeltOrd, nyttOrd);
            System.out.println("\nEtter erstatning av" + gammeltOrd + "med" + nyttOrd);
            System.out.println(behandler.hentTekst());

            System.out.println("\nTeksten i store bokstaver:");
            System.out.println(behandler.hentTekstStor());
        }
    }
}
