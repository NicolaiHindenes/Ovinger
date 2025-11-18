package oving9;

public class Student {
    private final String navn;
    private int antOppg;

    //konstruktør
    public Student(String navn, int antOppg){
        this.navn = navn;
        this.antOppg = antOppg;
    }

    //hent navn
    public String getNavn(){
        return navn;
    }

    //hent antall oppgaver
    public int getAntOppg(){
        return antOppg;
    }

    //øk antall oppgaver
    public void økAntOppg(int økning){
        if (økning > 0){
            antOppg += økning;
        }
    }

    //to string
    @Override
    public String toString(){
        return navn + " har fått godkjent " + antOppg + " oppgaver.";
    }
}