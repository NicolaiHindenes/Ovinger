package oving10.oppgave2;

import java.util.List;

public class Meny {
    private final String navn;
    private final List<Rett>  retter;

    //konstruktør
    public Meny(String navn, List<Rett> retter){
        this.navn = navn;
        this.retter = retter;
    }

    public String getnavn(){
        return navn;
    }

    public List<Rett> getRetter(){
        return retter;
    }

    //sumerer prisene til alle rettene
    public double totalPris() {
        double total = 0;
        for(Rett r : retter){
            total += r.getPris();
        }
        return total;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Meny: ").append(navn).append("\n");
        for(Rett r : retter){
            sb.append(" - ").append(r).append("\n");
        }
        sb.append("Totalpris: ").append(totalPris()).append("kr\n");
        return sb.toString();
    }
}
