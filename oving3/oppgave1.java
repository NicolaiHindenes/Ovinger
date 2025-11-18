
/** 
 * Øving 3 Kontrollstrukturen løkke
 * 
 * Oppgave 1:
 * Lag et program som skriver ut en del av multiplikasjonstabellen, for eksempel fra 13-15. 
 * Da skal utskriften se omtrent slik ut (prikkene skal erstattes med regnestykker).
 * 13-gangen:
 * 13 x 1 = 13
 * 13 x 2 = 26
 * ...
 * 13 x 10 = 130
 * 14-gangen:
 * 14 x 1 = 14
 * 14 x 2 = 28
 * …
 * 14 x 10 = 140
 * 15-gangen:
 * 15 x 1 = 15
 * 15 x 2 = 30
 * …
 * 15 x 10 = 150
 * Brukeren skal velge hvilken del av tabellen som skal skrives ut.
*/

import java.util.Scanner;

class gangetabell {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // får et start tall fra brukeren
        System.out.println("Hvilket tall vil du tabellen skal starte med?");
        int startTall = scanner.nextInt();

        // får et slutt tall fra brukeren
        System.out.println("Hvilket tall vil du tabellen skal slutte med?");
        int sluttTall = scanner.nextInt();

        // for løkke som kjører hver gang starttallet er mindre en sluttalet og øker starttallet med en
        for (int tall = startTall; tall <= sluttTall; tall++) {
            System.out.println(tall + "-gangen");
            // for løkke som kjører 10 ganger og ganger tallet fra 1 til 10
            for (int i = 1; i <= 10; i++) {
                System.out.println(tall + "x" + i + "=" + (tall * i));
            }
            System.out.println();
        }
        scanner.close();
    }
}
