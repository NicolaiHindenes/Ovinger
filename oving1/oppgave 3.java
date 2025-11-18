/** 
 * Øving 1 Variabler, datatyper og uttrykk
 * Oppgave 3
 * Skriv et program som leser inn et antall sekunder og beregner hvor mange timer, 
 * minutter ogsekunder dette er. 
 * (Hint: Bruk heltallsdivisjon.) Sett opp testdatasett og prøv ut programmet.
*/

import java.util.Scanner;

class sekundOmregning {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Antall sekunder: ");
        int sekunder = scanner.nextInt();

        int timer = sekunder / 3600; // regner ut hvor mange timer det er i heltall
        int minutter = (sekunder % 3600) / 60; // regner ut hvor mange minutter det er av resten av sekundene
        int restSekunder = ((sekunder % 3600) % 60); // regner ut hvor mange sekunder det er i rest etter antall timer og minutter er regnet ut
        System.out.println(sekunder + " sekunder er det samme som " + timer + " timer, " + minutter + " minutter og " + restSekunder + " sekunder");
        scanner.close();
    }
}
