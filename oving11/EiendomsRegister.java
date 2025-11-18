package oving11;

import java.util.ArrayList;

public class EiendomsRegister {
    private final ArrayList<Eiendom> eiendommer = new ArrayList<>();
    
    //metode for å legge til en eiendom
    public void leggTilEiendom(Eiendom e) {
        eiendommer.add(e);
    }

    //metode for å skrive ut alle eiendommene
    public void skrivUtAlle() {
        for (Eiendom e : eiendommer) {
            System.out.println(e);
        }
    }

    //metode for å finne en spesifik eiendom
    public Eiendom finnEiendom(int kommunenr, int gnr, int bnr) {
        for (Eiendom e : eiendommer){
            if (e.getKommunenr() == kommunenr && e.getGnr() == gnr && e.getBnr() == bnr) {
                return e;
            }
        }
        return null;
    }

    //metode for å regne ut gjennomsnittsareal av alle eiendommene
    public double gjennomsnittsAreal() {
        if (eiendommer.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (Eiendom e : eiendommer) {
            sum += e.getAreal();
        }
        return sum / eiendommer.size();
    }
}
