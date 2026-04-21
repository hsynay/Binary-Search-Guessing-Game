/*package tests;

import java.util.Scanner;

public class Q2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Bu oyun için binary search benzeri bir yapı kullandım.
		
		Scanner input = new Scanner(System.in);

        int altSinir = 0;
        int ustSinir = 100;

        System.out.println("Bilgisayar 0 ile 100 arasında tuttuğunuz sayıyı tahmin etmeye başlıyor.");
        int tutulanSayi = (int) (Math.random() * 101);		// İlk tahmin için rastgele 0 ile 100 arasında rastgele sayı alma

        oyunuBaslat(input, altSinir, ustSinir, tutulanSayi);
    }

    public static void oyunuBaslat(Scanner input, int altSinir, int ustSinir, int tutulanSayi) {
       
    	String cevap = "0";		//Son if koşulunda kullanmak için for döngüsü dışında tanımladım
        int i;					//Son if koşulunda kullanmak için for döngüsü dışında tanımladım

        for (i = 0; i < 5; i++) {
            int tahmin = (int) (Math.random() * (ustSinir - altSinir + 1) + altSinir); 		//Baştaki 0 ile 100 arasındaki sınırı her tahminde güncelledim.	

            System.out.println("\nBilgisayarın tahmini: " + tahmin);
            System.out.print("Tutulan sayı daha düşükse 'lower', daha yüksekse 'higher', eşitse 'correct' girin: ");

            cevap = input.next();

            if (cevap.equalsIgnoreCase("correct")) {
                System.out.println("Bilgisayar doğru tahmin etti.");
                break;
            } else if (cevap.equalsIgnoreCase("lower")) {
                ustSinir = tahmin - 1;
            } else if (cevap.equalsIgnoreCase("higher")) {
                altSinir = tahmin + 1;
            } else {
                System.out.println("\n\nGeçersiz giriş. Oyun tekrar başlatılıyor 'lower', 'higher' veya 'correct' girin.");
                i = 0;		// Geçersiz giriş yapılırsa döngü başa alınıp oyun tekrar başlatılıyor
            }
        }

        if (i >= 5 && !cevap.equalsIgnoreCase("correct")) {// 5 tahmin hakkı dolması durumnda ve 5. tahminde de aklınızda tuttuğunuz sayı bulunamaz ise oyun bitiyor.
            System.out.println("Oyun bitti. Sayıyı doğru tahmin edemedi. ");
        }
    }
		
	}*/


package tests;

import java.util.Scanner;

public class Q2 {

	public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int low = 1;
        int high = 1000;

        System.out.println("Number Guessing Game (Binary Search)\n");
        System.out.println("Pick a number between 1 and 1000, and I will guess it.");
        System.out.println("Commands: 'higher', 'lower', 'correct'\n");

        startGame(input, low, high);
    }

    public static void startGame(Scanner input, int low, int high) {
        int attempts = 0;
        boolean isFound = false;

        while (low <= high) {
            attempts++;
            // Binary Search logic: Always guess the middle point
            int guess = low + (high - low) / 2;

            System.out.println("\nAttempt #" + attempts + " - My guess: " + guess);
            System.out.print("Your response: ");
            String response = input.next().toLowerCase();

            if (response.equals("correct")) {
                System.out.println("\nAwesome! I found it in " + attempts + " attempts.");
                isFound = true;
                break;
            } else if (response.equals("lower")) {
                high = guess - 1;
            } else if (response.equals("higher")) {
                low = guess + 1;
            } else {
                System.out.println("Invalid input! Please use 'lower', 'higher', or 'correct'.");
                attempts--; // Do not count invalid inputs as an attempt
            }
        }

        if (!isFound) {
            System.out.println("\nSomething went wrong. Please ensure your responses are consistent.");
        }
    }
}