public class BubbleSortUPD {

    public static void bubbleSortContador(int[] arr) {
        int n = arr.length;
        int comparaciones = 0;
        int intercambios = 0;
        boolean swapped;

        for (int i = 0; i < n - 1; i++) {
            swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                comparaciones++;

                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    intercambios++;
                    swapped = true;
                }
            }

            if (!swapped) break;
        }

        System.out.println("Comparaciones: " + comparaciones);
        System.out.println("Intercambios: " + intercambios);
    }

    public static void imprimir(int[] arr) {
        for (int x : arr) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        int[] arr = {5, 3, 8, 2};

        imprimir(arr);
        bubbleSortContador(arr);
        imprimir(arr);
    }
}
