public class BubbleSort {

    public void ordenar(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            boolean cambio = false;

            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int t = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = t;
                    cambio = true;
                }
            }

            if (!cambio) {
                break;
            }
        }
    }
}
