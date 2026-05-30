import java.util.Scanner;

/**
 * Główna klasa uruchomieniowa
 * Program do sprawdzania czy dwa napisy są anagramami
 */

public class Main{
    /**
     * Główna funkcja uruchomieniowa
     * @param args - nie uzywamy
     */
    public static void main(String[] args){
        System.out.printf("Pragram na zaliczenie sprawdzający czy dwa napisy są anagramami.");
        //wczytywanie napisów do sprawdzenia
        String napis1 = wczytajNapis("Podaj pierwszy napis: \n");
        String napis2 = wczytajNapis("Podaj drugi napis: \n");
        //sprawdzenie czy są anagramami
        if(czyAnagramy(napis1, napis2)){
            System.out.printf("Napisy %s, %s są anagramami.\n", napis1, napis2);
        } else{
            System.out.printf("Napisy %s, %s nie są anagramami.\n", napis1, napis2);
        }

    }

    /**
     * Metoda sprawdzająca czy napis1 i napis2 są anagramami
     * @param napis1 - pierwszy napis
     * @param napis2 - drugi napis
     * @return - true, gdy są anagramami, false, gdy nie są anagramami
     */

    private static boolean czyAnagramy(String napis1, String napis2) {
        //sprawdzam czy długości napisów są takie same
        if(napis1.length() != napis2.length()){
            return false; //jeżeli nie to nie są to anagramy
        } else{
            //sortuje litery w napisach
            String napis1Sort = sortuj(napis1);
            String napis2Sort = sortuj(napis2);
            //porównuje posortowane litery
            if(napis1Sort.equals(napis2Sort)){
                return true; //jeżeli posortowane napisy są równe to są anagramami
            }else{
                return false; // jeżeli nie są równe to nie są anagramami
            }
        }
    }

    /**
     * Metoda sortująca litery w napisie
     * @param napis - napis, którego litery będą sortowane
     * @return - napis z posortowanymi literami
     */

    private static String sortuj(String napis) {
        //zamieniam napis na tablicę znaków
        char[] znaki = napis.toCharArray();
        boolean posortowane = false;
        // podczas gdy była jakakolwiek zamiana kolejności znaków to
        //znaczy ze tablica nie jest jeszcze posortowana
        while(!posortowane){
            posortowane = true; //zakładam że tablica jest posortowana
            //sprawdzam po kolei wszystkie znaki do przed ostatniego
            for (int i = 0; i < znaki.length-1; i++) {
                if(znaki[i]>znaki[i+1]){
                    //jeżeli znak z następnym jest większy to zamienia sie ich kolejność
                     char pom = znaki[i];
                    znaki[i] = znaki[i+1];
                    znaki[i+1] = pom;
                    posortowane = false;//była zamiana to znaczy że jeszcze tablica jest nieposortowana
                }
            }
        }
        //sklejenie znaków w napis
        String wynik = new String(znaki);
        //zwrócenie posortowanego napisu
        return wynik;
    }

    /**
     * Metoda wczyująca napis z klawiatury
     * @param s - komunikat zachęcający do wprowadzenia napisu
     * @return - wprowadzony napis
     */

    private static String wczytajNapis(String s) {
        //wczytanie napisów do porówania z klawiatury
        Scanner scanner =  new Scanner(System.in);
        System.out.printf("%s", s);
        return scanner.nextLine();
    }
}