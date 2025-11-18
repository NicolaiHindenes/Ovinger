/**
 * Oppgave 1
 * Lag en klasse for å regne med brøk.
 * 
 * Klassen skal ha to konstruktører:
 * • Den ene konstruktøren tar teller og nevner som argument. 
 *   Hvis nevneren er 0, skal et unntaksobjekt av typen IllegalArgumentException kastes.
 * • Den andre konstruktøren tar kun telleren som argument. Da skal nevneren settes lik 1.
 * 
 * Klassen skal ha get-metoder, men ikke set-metoder.
 * Klassen skal ha metoder for å summere, subtrahere, multiplisere og dividere en brøk (this) 
 * med en annen brøk (parameter til metoden). 
 * Metodene har ikke returverdi, men etter atoperasjonen er utført, ligger resultatet i this.
 * Du kan se bort fra at resultatet av operasjonen bør forkortes.
 * Lag testklient som del av klassen.
 * Ekstraoppgave: Sørg for å forkorte brøkene.
 */

class Brok {
    private int teller;
    private int nevner;

    public Brok(int teller, int nevner) {
        if (nevner == 0) {
            throw new IllegalArgumentException("Nevner kan ikke være 0");
        }
        this.teller = teller;
        this.nevner = nevner;
    }

    public Brok(int teller) {
        this.teller = teller;
        this.nevner = 1;
    }

    public int getTeller() {
        return teller;
    }

    public int getNevner() {
        return nevner;
    }

    public void summer(Brok annen) {
        teller = teller * annen.nevner + annen.teller * nevner;
        nevner = nevner * annen.nevner;
    }

    public void subtraher(Brok annen) {
        teller = teller * annen.nevner - annen.teller * nevner;
        nevner = nevner * annen.nevner;
    }

    public void multipliser(Brok annen) {
        teller = teller * annen.teller;
        nevner = nevner * annen.nevner;
    }

    public void divider(Brok annen) {
        teller = teller * annen.nevner;
        nevner = nevner * annen.teller;
    }

    @Override
    public String toString() {
        return teller + "/" + nevner;
    }

    public static void main(String[] args) {
        Brok b1 = new Brok(1, 2);
        Brok b2 = new Brok(3); 

        System.out.println("\nVerdier b1 og b2:");
        System.out.println("b1 = " + b1);
        System.out.println("b2 = " + b2);

        b1.summer(b2);
        System.out.println("\nb1 + b2 = " + b1);

        b1 = new Brok(1, 2);
        b1.subtraher(b2);
        System.out.println("\nb1 - b2 = " + b1);

        b1 = new Brok(1, 2);
        b1.multipliser(b2);
        System.out.println("\nb1 * b2 = " + b1);

        b1 = new Brok(1, 2);
        b1.divider(b2);
        System.out.println("\nb1 / b2 = " + b1);
    }
}
