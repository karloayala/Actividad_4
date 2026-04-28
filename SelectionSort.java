public class SelectionSort{

    public static void main(String[] args) {

        int[] arr = {5, 3, 8, 2};
        int n = arr.length;

        int comparaciones = 0;
        int intercambios = 0;

        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                comparaciones++;

                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            if (minIndex != i) {
                int temp = arr[i];
                arr[i] = arr[minIndex];
                arr[minIndex] = temp;

                intercambios++;
            }
        }

        for (int x : arr) {
            System.out.print(x + " ");
        }

        System.out.println("\nComparaciones: " + comparaciones);
        System.out.println("Intercambios: " + intercambios);
    }
}
