package oving10.oppgave2;

import java.util.*;

public class testklient {
    public static void main(String[] args) {
        MenyRegister register = new MenyRegister();

        //registr ny rett
        Rett r1 = new Rett("Fiskeboller", "hovedrett", 120, "fiskeboller, hvit saus, poteter");
        Rett r2 = new Rett("Spaghetti Bolognese", "hovedrett", 150, "Pasta, kjøttsaus");
        Rett r3 = new Rett("Pannekaker", "dessert", 85, "mel, egg, melk, smør");
        Rett r4 = new Rett("Salat", "forrett", 80, "salatblader, tomat, agurk, løk, mozzarella");
        register.registrerRett(r1);
        register.registrerRett(r2);
        register.registrerRett(r3);
        register.registrerRett(r4);

        //finne en spesifik rett
        System.out.println("Finne rett med navn 'Fiskeboller': " + register.finnRett("Fiskeboller"));

        //finne alle av en gitt type
        System.out.println("\nForretter:");
        for (Rett r : register.finnRetterAvType("forrett")) {
            System.out.println(r);
        }

        //registrer ny meny som består av retter
        Meny meny1 = new Meny("Italiensk Klassisk", Arrays.asList(r1, r2, r3));
        Meny meny2 = new Meny("Lett Italiensk", Arrays.asList(r4, r2));
        register.registrerMeny(meny1);
        register.registrerMeny(meny2);

        //finne menyene med totalpris innenfor et gitt intervall
        System.out.println("\nMenyer med pris mellom 200 og 250 kr:");
        for (Meny m : register.finnMenyerInnenforPris(200, 250)) {
            System.out.println(m);
        }
    }
}
