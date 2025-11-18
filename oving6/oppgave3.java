package oving6;

import java.util.Arrays;

class Matrise {
    private final double[][] data; //lagrer matriseverdiene
    private final int rows; //lagrer antall rader
    private final int cols; //lagrer antall kolonner

    public Matrise(double[][] data) {
        this.rows = data.length; //antall rader er lik lengden på dataene
        this.cols = data[0].length; //antall kolonner er lik lengden på første rad av dataene
        this.data = new double[rows][cols]; //lager en ny array data for å algre amtrisen internt

        for (int i = 0; i < rows; i++) {
                this.data[i] = Arrays.copyOf(data[i], cols); //dypkopierer hver rad fra matrisen slik at den er uavhengig av om vi endrer orginalmatrisen
        }
    }

    public int getRows(){
        return rows; //returnerer antall rader
    }

    public int getCols(){
        return cols; //returnerer antall kolonner
    }

    public Matrise addisjon(Matrise other) {
        if (other.rows != this.rows || other.cols != this.cols) {
            return null; //returnerer null hvis matrisene har ulik størrelse
        }

        double[][] result = new double[rows][cols]; //lager en ny array for resultatet
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                result[i][j] = this.data[i][j] + other.data[i][j]; //legger sammen de to matrisene element for element
            }
        }
        return new Matrise(result); //returnerer en ny matrise som inneholder summen
    }

    public Matrise multiplikasjon(Matrise other) {
        if (this.cols != other.rows) {
            return null; //returnerer null hvis ikke antall kolonner i den ene er lik antall rader i den andre matrisen
        }

        double[][] result = new double[rows][other.cols]; //lager en ny array for resultatet
        for (int i = 0; i < this.rows; i++) { //går over rader i den ene matrisen
            for (int j = 0; j < other.cols; j++) { //går over kolonner i den andre matrisen
                for (int k = 0; k < this.cols; k++) { //går over for kolonnene i den første matrisen
                    result[i][j] += this.data[i][k] * other.data[k][j]; //regner ut summen for element i, j
                }
            }
        }
        return new Matrise(result); //returnerer en ny matrise som inneholder resultatet
    }

    public Matrise transponering() {
        double[][] result = new double[cols][rows]; //lager en ny array for resultat men cols og rows er omvendt av originalmatrisen
        for (int i = 0; i < rows; i++) { 
            for (int j = 0; j < cols; j++) {
                result[j][i] = data[i][j]; //gjør at radene blir til kolonner og kolonnene blir til rader i originalmatrisen
            }
        }
        return new Matrise(result); //returnerer en ny matrise som inneholder resultatet
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(); //lager ny stringbuilder objekt kalt sb
        for (double[] row : data) {
            sb.append("["); //går gjennom for hver rad i matrisen og starter med en [
            for (double val : row) {
                sb.append(val).append(" "); //går gjennom hvert element i raden og legger til verdien med et mellomrom
            }
            sb.append("]\n"); //etter at alle verdiene i raden er lagt inn lukkes raden med en ]
        }
        return sb.toString(); //gjør sb om til en vanlig string
    }   
}

public class oppgave3 {
    public static void main(String[] args) {
        double[][] aData = {
            {1, 2, 3},
            {4, 5, 6}
        };

        double[][] bData = {
            {7, 8, 9},
            {10, 11, 12}
        };

        double[][] cData = {
            {1, 2},
            {3, 4},
            {5, 6}
        };

        Matrise A = new Matrise(aData);
        Matrise B = new Matrise(bData);
        Matrise C = new Matrise(cData);

        System.out.println("Matrise A:");
        System.out.println(A);

        System.out.println("Matrise B:");
        System.out.println(B);

        System.out.println("Matrise C:");
        System.out.println(C);

        System.out.println("A + B:");
        System.out.println(A.addisjon(B));

        System.out.println("A * C:");
        System.out.println(A.multiplikasjon(C));

        System.out.println("Transponering av A:");
        System.out.println(A.transponering());
    }
}
