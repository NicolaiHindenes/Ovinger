package oving6;

class tekstAnalyse {
    private final int[] antallTegn; //antalltegn er at helltalls array der hver plass er en bestemt bokstav
    private final String tekst; //lagrer selve teksten
   
    public tekstAnalyse(String tekst) {
        this.tekst = tekst.toLowerCase(); //gjør teksten til små bokstaver
        antallTegn = new int[27]; //definerer antall tegn som et array med 27 elementer

        for(int i = 0; i < tekst.length(); i++){ //går gjennom hvert element i teksten
            char tegn = this.tekst.charAt(i); //lagrer tegnet på plass i i tegn

            if(tegn >= 'a' && tegn <= 'z'){ 
                antallTegn[tegn - 'a']++; //hvis tegn er en bokstav mellom a og z økes antall tegn for den bokstaven med 1
            } else{
                antallTegn[26]++; //hvis tegn ikke er en bokstav økes element 26 med 1
            }
        }
    }

    public int antallForskjelligeBokstaver(){
        int antall = 0; //definerer antall som 0
        for(int i = 0; i < 26; i++){
            if(antallTegn[i] > 0){ 
                antall += 1; //øker antall hvis antalltegn er større enn 0
            }
        }
        return antall;
    }

    public int totaltAntallBokstaver(){
        int sum = 0; //definerer sum som 0
        for(int i = 0; i < 26; i++){
            sum += antallTegn[i]; //øker sum med antalltegn for hver bokstav
        }
        return sum;
    }

    public double prosentIkkeBokstaver(){
        int ikkeBokstaver = antallTegn[26]; //definerer ikkeBokstav som det siste elementet i antalltegn
        int totalt = tekst.length(); //definerer totalt som lengden av teksten
        if (totalt > 0){
            return ((double) ikkeBokstaver / totalt) * 100; //regner ut prosenten av teksten som ikke er bokstaver
        } else {
            return 0;
        }
    }

    public int antallBestemtBokstav(char bokstav){
        bokstav = Character.toLowerCase(bokstav); //definerer bokstav som liten bokstav for å skille mellom store og små

        if (bokstav >= 'a' && bokstav <= 'z') {
            return antallTegn[bokstav - 'a']; //returnerer antallet av den bestemte bokstaven
        } 
        return 0;
    }

    public String vanligsteBokstav() {
        int maks = 0; //definerer som 0
        for (int i = 0; i <26; i++) {
            if (antallTegn[i] > maks) { //går gjennom for alle bokstavene og hvis den er større enn maks blir den den nye maksen
                maks = antallTegn[i];
            }
        }
        StringBuilder sb = new StringBuilder(); //lager ny stringbuilder objekt kalt sb
        for (int i = 0; i < 26; i++) {
            if (antallTegn[i] == maks) { //hvis antallet at en bokstav er det samme som maksen
                sb.append((char) ('a' + i)); //legger til bokstaven i stringbuilder og konverterer til riktig ASCII-tegn
                sb.append(" "); //lager et mellomrom for hvis det er flere vanligste bokstav
            }
        }
        return sb.toString(); //gjør sb om til en vanlig string
    }

}


