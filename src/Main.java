import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BubbleSort bs = new BubbleSort();

        System.out.print("Cantidad de numeros: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            nums[i] = sc.nextInt();
        }

        int[] original = new int[n];
        for (int i = 0; i < n; i++) {
            original[i] = nums[i];
        }

        bs.ordenar(nums);

        int minimo = nums[0];
        int maximo = nums[n - 1];
        int dif = maximo - minimo;

        System.out.print("Arreglo original: ");
        mostrar(original);

        System.out.print("Arreglo ordenado: ");
        mostrar(nums);

        System.out.println("Minimo: " + minimo);
        System.out.println("Maximo: " + maximo);
        System.out.println("Diferencia: " + dif);
    }

    public static void mostrar(int[] a) {
        System.out.print("[");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i]);
            if (i < a.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}
