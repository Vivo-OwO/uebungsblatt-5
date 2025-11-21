package h1;

public class H1_main {
    public static void main(String[] args) {
        // Beispiel-Initialisierung – die Korrektur setzt hier andere Werte ein
        int[] myArray = {5, 6, 7, 10};

        int left = 0;                     // linker Index
        int right = myArray.length - 1;   // rechter Index

        while (left < right) {
            // Werte tauschen
            int tmp = myArray[left];
            myArray[left] = myArray[right];
            myArray[right] = tmp;

            left++;   // nach rechts wandern
            right--;  // nach links wandern
        }

        // optional: zum Kontrollieren ausgeben
        for (int i = 0; i < myArray.length; i++) {
            System.out.print(myArray[i] + " ");
        }
    }
}

