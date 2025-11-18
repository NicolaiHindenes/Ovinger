package oving11;

public class Eiendom {
    private final String kommunenavn;
    private final int kommunenr;
    private final int gnr;
    private final int bnr;
    private final String bruksnavn;
    private final double areal;
    private final String eier;

    //konstruktør
    public Eiendom(String kommunenavn, int kommunenr, int gnr, int bnr, String bruksnavn, double areal, String eier) {
        this.kommunenavn = kommunenavn;
        this.kommunenr = kommunenr;
        this.gnr = gnr;
        this.bnr = bnr;
        this.bruksnavn = bruksnavn;
        this.areal = areal;
        this.eier = eier;
    }

    public int getKommunenr(){
        return kommunenr;
    }

    public int getGnr() {
        return gnr;
    }

    public int getBnr(){
        return bnr;
    }

    public double getAreal(){
        return areal;
    }

    @Override
    public String toString(){
        return kommunenr + "-" + gnr + "/" + bnr + "(" + kommunenavn + ")" + "\nBruksnavn: " + 
                (bruksnavn == null ? "Ingen" : bruksnavn) + 
                "\nAreal: " + areal + " m2" + 
                "\nEier: " + eier + "\n";
    }
}
