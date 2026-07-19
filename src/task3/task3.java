import java.util.ArrayDeque;
import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        ArrayDeque<Integer> shelf = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            int operation = sc.nextInt();

            if (operation == 1) {
                int disk = sc.nextInt();
                shelf.addFirst(disk);
            } else if (operation == 2) {
                int disk = sc.nextInt();
                shelf.addLast(disk);
            } else if (operation == 3) {
                System.out.println(shelf.removeFirst());
            } else if (operation == 4) {
                System.out.println(shelf.removeLast());
            }
        }

        sc.close();
    }
}