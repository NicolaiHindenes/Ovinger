/** 
 * Øving 1 Variabler, datatyper og uttrykk
 * Oppgave 1:
 * Skriv et program som regner om fra tommer til centimeter. 
 * En tomme er 2,54 centimeter. Sett
 * opp testdatasett og prøv ut programmet.
*/

import java.util.Scanner;

class omregningTilCentimeter {
    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args){
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Antall tommer: ");
        double tommer = scanner.nextDouble(); // definerer tommer som inputet til brukeren
        double centimeter = tommer * 2.54;  // regner om fra tommer til centimeter
        System.out.println(tommer + " tommer er det samme som " + centimeter + " centimeter");    
        scanner.close();
    }
}
