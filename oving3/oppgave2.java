/** 
 * Øving 3 Kontrollstrukturen løkke
 * 
 * Oppgave 2 
 * Skriv et program som finner ut om et tall er et primtall. 
 * Et primtall er et tall som kun kan deles med 1 og med seg selv uten å få rest. 
 * Les inn tallet fra brukeren og la programmet repetere slik at flere tall kan analyseres
*/

import java.util.Scanner;

class primtallSjekk {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);

        // definerer svar som ja slik at while løkken kjører
        String svar = "ja";

        // en while løkke som kjører så lenge brukeren har svart ja på om den vil sjekke et nytt tall
        while (svar.equalsIgnoreCase("ja")){
            System.out.println("Hvilket tall vil du sjekke om er et primtall?"); // spør brukeren om hvilket tall den vil prøve
            int tall = scanner.nextInt();

            // dersom erPrimtall funksjonen returnerer true er tallet et primtall elers er det ikke et primtall
            if (erPrimtall(tall)){
                System.out.println(tall + " er et primtall");
            } else {
                System.out.println(tall + " er ikke et primtall");
            }

            // spør brukeren om den vil sjekke et nytt tall og definerer svar som inputten
            System.out.println("Vil du sjekke et nytt tall? (ja/nei)");
            svar = scanner.next();
        } 
        scanner.close();
    }

    // en funksjon som sjekker om tallet er et primtall
    public static boolean erPrimtall(int n){
        if (n <= 1){ // hvis taller er mindre eller lik 1 er det et primtall
            return false;
        } 
        for (int i = 2; i <= Math.sqrt(n); i++){ // sjekker opp til kvadratroten av tallet
            if (n % i == 0){  // deler tallet på i og dersom det er lik 0 er det et primtall
                return false;
            }
        }
        return true;
    }
}
