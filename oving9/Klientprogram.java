package oving9; 

public class Klientprogram {
    public static void main(String[] args) {
        OppgaveOversikt oversikt = new OppgaveOversikt(10);

        // Registrer noen studenter
        oversikt.registrerNyStudent("Anna", 3);
        oversikt.registrerNyStudent("Bjørn", 5);
        oversikt.registrerNyStudent("Clara", 2);

        System.out.println(oversikt);

        // Øk antall oppgaver for en student
        oversikt.økAntOppgaver("Anna", 2);
        oversikt.økAntOppgaver("Clara", 1);
        System.out.println("Etter oppdatering:\n" + oversikt);

        // Finn antall oppgaver for en bestemt student
        System.out.println("Bjørn har løst " + oversikt.finnAntOppgaver("Bjørn") + " oppgaver.");

        // Vis totalt antall studenter
        System.out.println("Antall studenter registrert: " + oversikt.getAntStud());
    }
}
