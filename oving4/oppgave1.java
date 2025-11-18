/**
 * Øving 4 OOP, Klasser
 * 
 * Oppgave 1
 * Lag en klasse Valuta med minst en konstruktør. 
 * Klassen skal ha metoder for å regne fra og til norske kroner.
 * Lag et klientprogram som oppretter minst tre objekter som representerer forskjellige valutaer.
 * Brukeren skal få tilbud om å regne om flere ulike beløp i de forskjellige valutaene til norske kroner.
 * 
 * Programmet må altså presentere en meny for brukeren. Den kan for eksempel se sånn ut:
 * Velg valuta:
 * 1: dollar
 * 2: euro
 * 3: svenske kroner
 * 4: avslutt
 * Brukeren skriver inn ett av tallene 1, 2 eller 3 (eller 4 for avslutt). 
 * Dette skal styre programflyten slik at riktig valutaobjekt blir brukt
 */


import java.util.Scanner;

class Valuta {
    private final String navn; // navn på valutaen brukeren vil finne ut av
    private final double kurs; // kursen til valutaen

    public Valuta(String navn, double kurs){ // kostruktøren
        this.navn = navn;
        this.kurs = kurs;

    }

    public double tilNOK(double belop){ // regner fra valuten til norske kroner
        return belop * kurs;
    }

    public double fraNOK(double belop){ // regner fra norske kroner til valutaen
        return belop / kurs;
    }

    public String getNavn(){  // for å hente navnet til valutaen
        return navn;
    }
}


@SuppressWarnings("unused")
class ValutaKalkulator {
    public static void main(String[] args){
        try (Scanner scanner = new Scanner(System.in)) {
            Valuta dollar = new Valuta("Dollar", 9.84); // oppretter valutaobjekt for dollar
            Valuta euro = new Valuta("Euro", 11.58); // oppretter valutaobjekt for euro
            Valuta sek = new Valuta("Svenske kroner", 1.06);// oppretter valutaobjekt for sek
            
            boolean fortsett = true; // definerer booleanen fortsett som sann
            
            while(fortsett){ // kjører så lenge fortsett = true
                System.out.println("\nVelg Valuta");
                System.out.println("1. Dollar");
                System.out.println("2. Euro");
                System.out.println("3. Svenkse kroner");
                System.out.println("4. Avslutt");
                
                int valg = scanner.nextInt(); // lagrer inputen fra brukeren i valg
                
                if(valg == 4){
                    fortsett = false;
                    System.out.println("Avslutter programmet"); // avslutter programmet om valg = 4
                    break;
                }
                
                Valuta valgtValuta = null; // en variabel som den valgte valutaen blir lagt inn i
                switch (valg) {
                    case 1:
                        valgtValuta = dollar;
                        break;
                    case 2:
                        valgtValuta = euro;
                        break;
                    case 3:
                        valgtValuta = sek;
                        break;
                    default:
                        System.out.println("Ugyldig valg, prøv igjen");
                        continue;
                }
                
                System.out.println("Vil du:");
                System.out.println("1. Regne fra " + valgtValuta.getNavn() + " til NOK");
                System.out.println("2. Regne fra NOK til " + valgtValuta.getNavn());
                
                int retning = scanner.nextInt(); // lagrer inputen fra brukeren i retning som er fra eller til NOK
                
                System.out.print("Oppgi beløp: ");
                double belop = scanner.nextDouble(); // lagrer inputen fra brukeren i beløp
                switch (retning) {
                    case 1:
                        // hvis retning er 1 så regner den til nok fra valutaen
                        double nok = valgtValuta.tilNOK(belop);
                        System.out.println(belop + " " + valgtValuta.getNavn() + " = " + nok + " NOK");
                        break;
                    case 2:
                        // hvis retning er 2 så renger den til valutaen fra nok
                        double valuta = valgtValuta.fraNOK(belop);
                        System.out.println(belop + " NOK = " + valuta + " " + valgtValuta.getNavn());
                        break;
                    default:
                        System.out.println("ugyldig valg");
                        break;
                }
            }
        } // oppretter valutaobjekt for dollar
    }
}
