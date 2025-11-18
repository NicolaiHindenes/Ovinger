package oving11;

import java.util.Scanner;

public class EiendomKlient {
    private static final Scanner scanner = new Scanner(System.in);
    private static final EiendomsRegister register = new EiendomsRegister();

    public static void main(String[] args) {
    
        //legger inn test-data
        register.leggTilEiendom(new Eiendom("Gloppen", 1445, 77, 631, null, 1017.6, "Jens Olsen"));
        register.leggTilEiendom(new Eiendom("Gloppen", 1445, 77, 131, "Syningom", 661.3, "Nicolay Madsen"));
        register.leggTilEiendom(new Eiendom("Gloppen", 1445, 75, 19, "Fugletun", 650.6, "Evilyn Jensen"));
        register.leggTilEiendom(new Eiendom("Gloppen", 1445, 74, 188, null, 1457.2, "Karl Ove Bråten"));
        register.leggTilEiendom(new Eiendom("Gloppen", 1445, 69, 47, "Høiberg", 1339.4, "Elsa Indregård"));

        int valg = -1;

        while (valg != 0) {
            System.out.println("\n--- Eiendomsregister ---");
            System.out.println("1. Registrere ny eiendom");
            System.out.println("2. Skriv ut alle eiendommer");
            System.out.println("3. Søk etter eiendom");
            System.out.println("4. Gjennomsnittlig areal");
            System.out.println("0. Avslutt");
            System.out.print("Velg: ");

            valg = scanner.nextInt();
            scanner.nextLine();

            switch (valg) {
                case 1:
                    registrer();
                    break;
                case 2:
                    register.skrivUtAlle();
                    break;
                case 3:
                    spesifikEiendom();
                    break;
                case 4:
                    System.out.println("Gjennomsnittsareal: " + register.gjennomsnittsAreal() + " m2");
                    break;
                case 0:
                    System.out.print("Avslutter");
                    break;
                default:
                    System.out.println("Ugyldig valg.");
                    break;
            }
        }
    }
      
    //for å registrere ny eiendom
    private static void registrer() {
        System.out.print("Kommunenavn: ");
        String kommunenavn = scanner.nextLine();
        System.out.print("Kommunenummer: ");
        int kommunenr = scanner.nextInt();
        System.out.print("Gnr: ");
        int gnr = scanner.nextInt();
        System.out.print("Bnr: ");
        int bnr = scanner.nextInt();
        System.out.print("Bruksnavn (Trykk enter for ingen bruksnavn): ");
        String bruksnavn = scanner.nextLine();
        if (bruksnavn.isEmpty()) {
           bruksnavn = null;
        }
        System.out.print("Areal (m2): ");
        double areal = scanner.nextDouble();
        System.out.print("Eier: ");
        String eier = scanner.nextLine();

        register.leggTilEiendom(new Eiendom(kommunenavn, kommunenr, gnr, bnr, bruksnavn, areal, eier));
        System.out.println("Eiendom registrert.");
    }

    //for å finne spesifik eiendom
    private static void spesifikEiendom() {
        System.out.print("Kommunenr: ");
        int kommunenr = scanner.nextInt();
        System.out.print("Gnr: ");
        int gnr = scanner.nextInt();
        System.out.print("Bnr: ");
        int bnr = scanner.nextInt();

        Eiendom funnet = register.finnEiendom(kommunenr, gnr, bnr);

        if (funnet != null) {
            System.out.println("\nFunnet eiendom:");
            System.out.println(funnet);
        } else {
            System.out.println("Ingen eiendom funnet");
        }
    }


}   

