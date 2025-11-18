/** 
 * Øving 2 Kontrollstrukturen valg
 * 
 * Oppgave 2
 * Lag et program som hjelper oss i forhold til følgende problemstilling: 
 * Kjøttdeig av merke A koster kr 35,90 for 450 gram, 
 * mens kjøttdeig av merke B koster kr 39,50 for 500 gram.
 * Hvilket merke er billigst?
*/

class kjøttdeigPris {
    public static void main(String[] args) {
        // definerer pris og vekt til merke A
        double prisA = 35.90;
        double gramA = 450;

        // definerer pris og vekt til merke B
        double prisB = 39.50;
        double gramB = 500;

        // regner ut kiloprisen til merke A og B
        double kiloPrisA = (prisA / gramA) * 1000;
        double kiloPrisB = (prisB / gramB) * 1000;

        if (kiloPrisA < kiloPrisB) {
            System.out.println("Merke A er billigst"); // printer dersom merke A er billigst
        } else if (kiloPrisA > kiloPrisB) {
            System.out.println("Merke B er billigst"); // printer dersom merke B er billigst
        } else {
            System.out.println("Begge merkene har samme pris per kilo"); // printer dersom begge merkene har samme kilopris
        }
    }
}
