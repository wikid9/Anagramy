import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        String napis1 = wczytajNapis("Podaj pierwszy napis: \n");
        String napis2 = wczytajNapis("Podaj drugi napis: \n");
        if(czyAnagramy(napis1, napis2)){
            System.out.printf("Napisy %s, %s są anagramami.\n", napis1, napis2);
        } else{
            System.out.printf("Napisy %s, %s nie są anagramami.\n", napis1, napis2);
        }

    }

    private static boolean czyAnagramy(String napis1, String napis2) {
        if(napis1.length() != napis2.length()){
            return false;
        } else{
            String napis1Sort = sortuj(napis1);
            String napis2Sort = sortuj(napis2);
            if(napis1Sort.equals(napis2Sort)){
                return true;
            }else{
                return false;
            }
        }
    }

    private static String sortuj(String napis) {
        char[] znaki = napis.toCharArray();
        boolean posortowane = false;
        while(!posortowane){
            posortowane = true;
            for (int i = 0; i < znaki.length-1; i++) {
                if(znaki[i]>znaki[i+1]){
                     char pom = znaki[i];
                    znaki[i] = znaki[i+1];
                    znaki[i+1] = pom;
                    posortowane = false;
                }
            }
        }
        String wynik = new String(znaki);
        return wynik;
    }

    private static String wczytajNapis(String s) {
        Scanner scanner =  new Scanner(System.in);
        System.out.printf("%s", s);
        return scanner.nextLine();
    }
}