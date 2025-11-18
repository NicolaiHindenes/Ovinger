package oving10.oppgave2;

import java.util.*;

public class MenyRegister {
    private final Map<String, Rett> retter;
    private final List<Meny> menyer;

    //konstruktør
    public MenyRegister() {
        retter = new HashMap<>();
        menyer = new ArrayList<>();
    }

    //registrer ny rett
    public void registrerRett(Rett rett) {
        retter.put(rett.getNavn(), rett);
    }

    //finne rett etter navn
    public Rett finnRett(String navn){
        return retter.get(navn);
    }

    //finne alle retter av en gitt type
    public List<Rett> finnRetterAvType(String type){
        List<Rett> resultat = new ArrayList<>();
        for(Rett r : retter.values()){
            if(r.getType().equalsIgnoreCase(type)){
                resultat.add(r);
            }
        }
        return resultat;
    }

    //registrere ny meny
    public void registrerMeny(Meny meny) {
        menyer.add(meny);
    }

    //finne menyer innenfor en totalpris
    public List<Meny> finnMenyerInnenforPris(double minPris, double maxPris) {
        List<Meny> resultat = new ArrayList<>();
        for(Meny m : menyer) {
            double total = m.totalPris();
            if(total >= minPris && total <= maxPris) {
                resultat.add(m);
            }
        }
        return resultat;
    }
}
