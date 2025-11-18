package oving6;

import java.util.Arrays;
import java.util.Random;

class tabellAntall {
    public static void main(String[] args) {
        Random random = new Random(); //objekt som kan generere random tall
        int[] antall = new int[10]; //array med 10  elementer

        for (int i = 0; i < 1000; i++) { //kjører løkken 1000 ganger
            int tall = random.nextInt(10); //tall blir et tilfeldig tall mellom 0 og 9
            antall[tall] += 1; //øker den tilsvarende verdien av tall med 1
        }


        System.out.println(Arrays.toString(antall)); //skriver ut arrayen antall
    }
}
