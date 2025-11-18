package oving6;

import java.util.Scanner;

public class oppgave2Klient {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("\nSkriv inn en tekst (eller 'exit' for å avslutte programmet):");
                String input = scanner.nextLine();
                if (input.equalsIgnoreCase("exit")) break;
                
                tekstAnalyse analyse = new tekstAnalyse(input);
                
                System.out.println("Antall forskjellige bokstaver: " + analyse.antallForskjelligeBokstaver());
                System.out.println("Totalt antall bokstaver: " + analyse.totaltAntallBokstaver());
                System.out.printf("Prosent ikke-bokstaver: %.2f%%\n", analyse.prosentIkkeBokstaver());
                System.out.println("Vanligste bokstav(er): " + analyse.vanligsteBokstav());
                
                System.out.print("Skriv inn en bokstav du vil sjekke: ");
                char bokstav = scanner.nextLine().charAt(0);
                System.out.println("Antall forekomster av '" + bokstav + "': " + analyse.antallBestemtBokstav(bokstav));
            }
        }
    }
}
