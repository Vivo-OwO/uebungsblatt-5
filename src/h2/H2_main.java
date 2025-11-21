package h2;

public class H2_main {
    public static void main(String[] args) {
        // Beispielwert – bei der Korrektur bekommt n andere Werte
        int n = 299;

        int digits = 0;
        int[] a = new int[9];   // automatisch mit 0 gefüllt

        // Anzahl der Ziffern bestimmen
        int temp = n;
        if (temp == 0) {
            digits = 1;
        } else {
            while (temp > 0) {
                digits++;
                temp = temp / 10;   // eine Ziffer "wegschneiden"
            }
        }

        // Ziffern ins Array schreiben (von rechts nach links)
        temp = n;
        int index = a.length - 1;   // fangen ganz rechts an

        if (temp == 0) {
            a[index] = 0;
        } else {
            while (temp > 0 && index >= 0) {
                int letzteZiffer = temp % 10;  // Rest bei Division durch 10
                a[index] = letzteZiffer;
                temp = temp / 10;              // Ziffer entfernen
                index--;
            }
        }

        // optional: zum Kontrollieren ausgeben
        System.out.println("digits = " + digits);
        System.out.print("a: ");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
