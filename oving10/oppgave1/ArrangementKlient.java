package oving10.oppgave1;

import java.util.*;

public class ArrangementKlient {
    private static final Scanner scanner = new Scanner(System.in);
    private static final ArrangementRegister register = new ArrangementRegister();

    public static void main(String[] args) {
        boolean ferdig = false;
        while(!ferdig) {
            System.out.println("\n---- Arrangement register ----");
            System.out.println("1. Registrer nytt arrangement");
            System.out.println("2. Finn arrangement på sted");
            System.out.println("3. Finn arrangement på dato");
            System.out.println("4. Finn arrangement i tidsintervall");
            System.out.println("5. List alle arrangementer sortert etter sted");
            System.out.println("6. List alle arrangementer sortert etter type");
            System.out.println("7. List alle arrangementer sortert etter dato");
            System.out.println("8. Aslutt programmet");
            System.out.println("Velg: ");

            int valg = Integer.parseInt(scanner.nextLine());

            switch(valg) {
                case 1:
                    registrer();
                    break;
                case 2:
                    finnPåSted();
                    break;
                case 3:
                    finnPåDato();
                    break;
                case 4:
                    finnITidsintervall();
                    break;
                case 5:
                    skrivUt(register.sorterEtterSted());
                    break;
                case 6:
                    skrivUt(register.sorterEtterType());
                    break;
                case 7:
                    skrivUt(register.sorterEtterDato());
                    break;
                case 8: 
                    ferdig = true;
                    break;
                default: 
                    System.out.println("Ugyldig valg.");
                    break;
            }
        }
    }

    //for å registrere ny rett
    private static void registrer(){
        System.out.println("Nummer: ");
        int nummer = Integer.parseInt(scanner.nextLine());
        System.out.println("Navn: ");
        String navn = scanner.nextLine();
        System.out.println("Sted: ");
        String sted = scanner.nextLine();
        System.out.println("Arrangør: ");
        String arrangør = scanner.nextLine();
        System.out.println("Type: ");
        String type = scanner.nextLine();
        System.out.println("Dato (yyyymmddttmm)");
        long dato = Long.parseLong(scanner.nextLine());

        Arrangement a = new Arrangement(nummer, navn, sted, arrangør, type, dato);
        register.registrerArrangement(a);
        System.out.println("Arrangement registrert");
    }

    //finne rett på sted
    private static void finnPåSted(){
        System.out.println("Oppgi sted: ");
        String sted = scanner.nextLine();
        skrivUt(register.finnArrangementerPåSted(sted));
    }

    //finne rett på dato
    private static void finnPåDato(){
        System.out.println("Oppgi dato (yyyymmdd): ");
        int dato = Integer.parseInt(scanner.nextLine());
        skrivUt(register.finnArrangemeterPåDato(dato));
    }

    //finne rett innenfor tidsintervall
    private static void finnITidsintervall(){
        System.out.println("Start (yyyymmddttmm): ");
        long start = Long.parseLong(scanner.nextLine());
        System.out.println("Slutt (yyyymmddttmm): ");
        long slutt = Long.parseLong(scanner.nextLine());
        skrivUt(register.finnArrangementerITidsintervall(start, slutt));
    }

    //metode for å skrive ut rett
    private static void skrivUt(List<Arrangement> liste) {
        if(liste.isEmpty()){
            System.out.println("Ingen arrangementer funnet");
        } else {
            for(Arrangement a : liste){
                System.out.println(a);
            }
        }
    }
}