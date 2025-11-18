/**
 * Oppgave 2
 * Du skal programmere terningspillet 100 med to spillere, A og B. 
 * Reglene er som følger:
 * 
 * A og B kaster terningen annenhver gang. 
 * Antall øyne på terningen er antall poeng oppnådd i denne runden. 
 * Poengene summeres fortløpende. 
 * Dersom en spiller kaster 1, settes summen tilbake til 0. 
 * Den som først passerer 100 poeng, har vunnet spillet.
 * 
 * Lag en klasse som simulerer en spiller. 
 * Den kan han sumPoeng som objektvariabel og metoder som heter getSumPoeng(), kastTerningen() og erFerdig().
 * For å simulere terningen skal du bruke klassen java.util.Random fra java-API-et. 
 * Denne klassen brukes til å lage rekker med tilfeldige tall. 
 * La et objekt av klassen være objektvariabel:
 * 
 * Java.util.Random tering= new java.util.Random(); // vi lager en tilfeldigtallgenerator
 * I metoden kastTerningen() henter du et tilfeldig tall i intervallet (0, 5) på følgende måte:
 * Int terningkast = terning.nextint(6);
 * Legg til 1 for å få et gyldig terningkast.
 * Lag et klientprogram som oppretter to objekter av klassen, ett for hver av spillerne. 
 * Lag en løkke som kjører inntil en av spillerne har vunnet. 
 * I hvert gjennomløp av løkken skal hver spiller kaste terningen en gang. 
 * Skriv ut rundenummer og poengsummene til hver av spillerne i hvert gjennomløp. 
 * Det er sannsynligvis mest praktisk å skrive til kommandovinduet her.
 * En raffinering av spillet kan være å kreve at man skal komme akkurat til 100. 
 * Dersom denne grensa er passert, skal neste kast trekkes fra poengsummen. 
 * Hvis man nå havner akkurat på 100, er man ferdig. 
 * Ellers legges neste kast til, og slik holder man på og legger til og 
 * trekker fra inntil man kommer akkurat til 100.
 */

 import java.util.Random;

 class Spiller {
    private int sumPoeng; // definerer sumPoeng
    private Random terning; // definerer terning

    public Spiller() { // konstruktør for spiller
        this.sumPoeng = 0;
        this.terning = new Random();
    }

    public int getSumPoeng() { // for å hente poengsum
        return sumPoeng;
    }

    public boolean erFerdig() { // definerer når spillet er ferdig
        return sumPoeng >= 100;
    }

    public int kastTerningen() {
        int terningkast = terning.nextInt(6) + 1; // terningkast er tilfeldig mellom 1 og 6

        if (terningkast == 1) { // hvis terningkastet er 1 så blir poengsumen satt til 0
            sumPoeng = 0;
        } else {
            sumPoeng += terningkast; // øker poengsummen med terningkast verdien
        }

        return terningkast;
    }
 }

 class TerningsSpill {
    public static void main(String[] args){
        Spiller spillerA = new Spiller();
        Spiller spillerB = new Spiller();

        int runde = 1;

        while (!spillerA.erFerdig() && !spillerB.erFerdig()) { // koden kjører så lenge ingen av spillerne har mer enn 100 poeng
            System.out.println("Runde " + runde);

            int kastA = spillerA.kastTerningen();
            System.out.println("Spiller A kaster " + kastA + ", Sum: " + spillerA.getSumPoeng());

            if (spillerA.erFerdig()) { // hvis spiller a får 100 eller mer så stopper spillet
                System.out.println("Spiller A har vunnet!");
                break;
            }

            int kastB = spillerB.kastTerningen();
            System.out.println("Spiller B kaster " + kastB + ", Sum: " + spillerB.getSumPoeng());

            if (spillerB.erFerdig()) { // hvis spiller b får 100 eller mer så stopper spillet
                System.out.println("Spiller B har vunent!");
                break;
            }

            runde++; // øker runde nr med 1
            System.out.println("---------------------------"); // legger til en strek mellom hvert kast
        }
    }
 }