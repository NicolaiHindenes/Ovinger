/**  
 * Øving 1 Variabler, datatyper og uttrykk
 * Oppgave 2
 * Skriv et program som regner om timer, minutter og sekunder til totalt antall sekunder. 
 * Sett opp testdatasett og prøv ut programmet.
*/

import java.util.Scanner;

class sekundBeregning {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Antall timer:");
        double timer = scanner.nextDouble(); // definerer timer som inputet til brukeren

        System.out.print("Antall minutter:");
        double minutter = scanner.nextDouble(); // definerer minutter som inputet til brukeren

        System.out.print("Antall sekunder:");
        double sekunder = scanner.nextDouble(); // definerer sekunder som inputet til brukeren

        double totaltAntallSekunder = (timer * 3600) + (minutter * 60) + sekunder; // regner ut antall sekunder
        System.out.println("Totalt antall sekunder er lik: " + totaltAntallSekunder);
        scanner.close();
    }
}
