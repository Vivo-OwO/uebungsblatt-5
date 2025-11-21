package h2;

public class H2_main {
    public static void main(String[] args) {

        int n = 299;

        int digits = 0;
        int[] a = new int[9];


        int temp = n;
        if (temp == 0) {
            digits = 1;
        } else {
            while (temp > 0) {
                digits++;
                temp = temp / 10;
            }
        }


        temp = n;
        int index = a.length - 1;

        if (temp == 0) {
            a[index] = 0;
        } else {
            while (temp > 0 && index >= 0) {
                int letzteZiffer = temp % 10;
                a[index] = letzteZiffer;
                temp = temp / 10;
                index--;
            }
        }


        System.out.println("digits = " + digits);
        System.out.print("a: ");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
