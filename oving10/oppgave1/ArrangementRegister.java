package oving10.oppgave1;

import java.util.*;

public class ArrangementRegister {
    final private ArrayList<Arrangement> arrangementer;

    public ArrangementRegister(){
        arrangementer = new ArrayList<>();
    }

    public void registrerArrangement(Arrangement a){
        arrangementer.add(a);
    }

    //finn alle arrangementer på et sted
    public List<Arrangement> finnArrangementerPåSted(String sted){
        List<Arrangement> resultat = new ArrayList<>();
        for(Arrangement a : arrangementer){
            if(a.getSted().equalsIgnoreCase(sted)){
                resultat.add(a);
            }
        }
        return resultat;
    }

    //finn alle arrangementer på en dato
    public List<Arrangement> finnArrangemeterPåDato(int dato){
        List<Arrangement> resultat = new ArrayList<>();
        for(Arrangement a : arrangementer){
            if(a.getDato() == dato){
                resultat.add(a);
            }
        }
        return resultat;
    }

    //finn alle arrangementer i et tidsintervall
    public List<Arrangement> finnArrangementerITidsintervall(long start, long slutt){
        List<Arrangement> resultat = new ArrayList<>();
        for(Arrangement a : arrangementer){
            if(a.getDato() >= start && a.getDato() <= slutt){
                resultat.add(a);
            }
        }
        resultat.sort(Comparator.comparingLong(Arrangement::getDato));
        return resultat;
    }

    //sorter etter sted
    public List<Arrangement> sorterEtterSted(){
        List<Arrangement> nyListe = new ArrayList<>(arrangementer);
        nyListe.sort(Comparator.comparing(Arrangement::getType));
        return nyListe;
    }

    //sortert etter type
    public List<Arrangement> sorterEtterType(){
        List<Arrangement> nyListe = new ArrayList<>(arrangementer);
        nyListe.sort(Comparator.comparing(Arrangement::getType));
        return nyListe;
    }

    //sortert etter dato
    public List<Arrangement> sorterEtterDato() {
        List<Arrangement> nyListe = new ArrayList<>(arrangementer);
        nyListe.sort(Comparator.comparing(Arrangement::getDato));
        return nyListe;
    }

    //returnerer alle ulike arrangementer
    public List<Arrangement> getAlleArrangementer(){
        return arrangementer;
    }
}
