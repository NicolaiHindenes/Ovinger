package oving9;

public class OppgaveOversikt{
    private final Student[] studenter;
    private int antStud = 0;

    //konstruktør
    public OppgaveOversikt(int maksAntall){
        studenter = new Student[maksAntall];
    }

    //finn antall studenter
    public int getAntStud(){
        return antStud;
    }

    //finn antall oppgaver til en bestemt student
    public int finnAntOppgaver(String navn){
        for(int i = 0; i < antStud; i++){
            if(studenter[i].getNavn().equalsIgnoreCase(navn)){
                return studenter[i].getAntOppg();
            }
        }
        return -1; //ikke funnet
    }

    //registrer ny student
    public boolean registrerNyStudent(String navn, int antOppg){
        if(antOppg < studenter.length){
            studenter[antStud] = new Student(navn, antOppg);
            antStud++;
            return true;
        }
        return false; //tabellen er full
    }

    //øk antall oppgaver for en student
    public boolean økAntOppgaver(String navn, int økning){
        for(int i = 0; i < antStud; i++) {
            if(studenter[i].getNavn().equalsIgnoreCase(navn)){
                studenter[i].økAntOppg(økning);
                return true;
            }
        }
        return false; //ikke funnet
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder("Oversikt over studenter:\n");
        for(int i = 0; i < antStud; i++) {
            sb.append(studenter[i].toString()).append("\n");
        }
        return sb.toString();
    }
}