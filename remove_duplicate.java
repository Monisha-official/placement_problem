package arrayproblem;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;
public class remove_duplicate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = sc.nextInt();

        Set<Integer> unique = new LinkedHashSet<>();
        for (int num : arr) {
            unique.add(num);
        }

        System.out.print("Array without duplicates: ");
        for (int num : unique) {
            System.out.print(num + " ");
        }
        sc.close();
    }
}
