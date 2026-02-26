import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        // int[] arr = {4, 2, 7, 1, 6, 0, 10};
        int[] arr = new int[10];
        System.out.println("Введите 10 элементов, каждое с новой строки, для создания массива:");
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int k = 1;
        int len = 4;
        while (k > 0) {
            k = 0;
            for (int i = 1; i < len; i++) {
                if (arr[i] < arr[i - 1]) {
                    int temp = arr[i];
                    arr[i] = arr[i-1];
                    arr[i-1] = temp;
                    k = i;
                }
            }
            len = k;
        }
        System.out.println("Отсортированный массив:");
        for (int arg : arr) {
            System.out.println(arg);
        }
    }
}