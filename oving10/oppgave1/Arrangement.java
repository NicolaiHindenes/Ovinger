package oving10.oppgave1;

public class Arrangement {
    private final int nummer;
    private final String navn;
    private final String sted;
    private final String arrangør;
    private final String type;
    private final long dato;

    //konstruktør
    public Arrangement(int nummer, String navn, String sted, String arrangør, String type, long dato){
        this.nummer = nummer;
        this.navn = navn;
        this.sted = sted;
        this.arrangør = arrangør;
        this.type = type;
        this.dato = dato;
    }

    public int getNummer(){
        return nummer;
    }

    public String getNavn(){
        return navn;
    }

    public String getSted(){
        return sted;
    }

    public String getArrangør(){
        return arrangør;
    }

    public String getType(){
        return type;
    }

    public long getDato(){
        return dato;
    }

    @Override
    public String toString(){
        return String.format("Nr: %d, Navn: %s, Sted: %s, Arrangør: %s, Type: %s, Tidspunkt: %d", nummer, navn, sted, arrangør, type, dato);
    }
}
