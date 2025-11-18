package oving7;

import java.util.Scanner;

public final class NyString {
    private final String tekst;

    //Konstruktør
    public NyString(String tekst){
        this.tekst = tekst;
    }

    //metode for å forkorte setningene
    public NyString forkort(){
        String[] ord = tekst.split(" ");
        StringBuilder forkortet = new StringBuilder();

        //for løkke som tar første tegn i hvert ord
       for (String ordDel : ord) {
            if (!ordDel.isEmpty()) {
                forkortet.append(ordDel.charAt(0));
            }
        }
        return new NyString(forkortet.toString());
    }

    //metode for å fjerne et gitt tegn fra setningen
    public NyString fjernTegn(char tegn){
        String nyTekst = tekst.replace(String.valueOf(tegn), "");
        return new NyString(nyTekst);
    }

    //returnerer teksten som string
    @Override
    public String toString(){
        return tekst;
    }

    //testprogram
   public static void main(String[] args){
        try (Scanner scanner = new Scanner(System.in)) {
            
            System.out.println("\nSkriv inn en tekst:");
            String input = scanner.nextLine();
            NyString s = new NyString(input);
            System.out.println("Forkortet:" + s.forkort());
            
            
            System.out.println("\nHvilket tegn vil du fjerne:");
            char tegn = scanner.nextLine().charAt(0);
            System.out.println("Forkortet:" + s.fjernTegn(tegn));
        }
    }
}


     

