/** 
 * Øving 2 Kontrollstrukturen valg
 * 
 * Oppgave 1
 * 
 * Et år er skuddår dersom det er delelig med 4. 
 * Unntaket er hundreårene, de må være delelig med 400.
 * Tegn aktivitetsdiagram som viser algoritmen for å finne ut om et år er skuddår. 
 * Årstallet skal leses inn fra brukeren. Sett opp testdata. Lag og prøv ut programmet
*/


/**
 * Aktivitetsdiagram
 * les årstall fra brukeren 
 *          |
 *          V
 * er det delelig med 400 -- ja --> [skuddår]
 *          | nei
 *          V
 * er det delelig med 100 -- ja --> [ikke skuddår]
 *          | nei
 *          V
 * er det delelig med 4 -- ja --> [skuddår]
 *          | nei
 *          V
 * [ikke skuddår]
 */

import java.util.Scanner;

class skuddaar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Hvilket årstall vil du sjekke? ");
        int aarstall = scanner.nextInt();

        if(aarstall % 400 == 0){
            // dersom årstall er delelig på 400 er det skuddår
            System.out.println(aarstall + " er et skuddår"); 
        } else if(aarstall % 100 == 0){
            // dersom årstall er delelig på 100 er det ikke skuddår 
            // dette er fordi noen århundrer er delelige på 4 og ikke 400, men de er alltid delelige på 100
            System.out.println(aarstall + " er ikke et skuddår"); 
        } else if(aarstall % 4 == 0){
            // dersom årstall er delelig på 4 er det skuddår
            System.out.println(aarstall + " er et skuddår");
        } else {
            // dersom årstallet ikke er delelig på 400 eller 4 er det ikke skuddår
            System.out.println(aarstall + " er ikke et skuddår");
        }
        
        scanner.close();
    }
}