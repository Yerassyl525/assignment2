import java.util.Scanner;
import java.util.Stack;

public class task4 {

    static void insertAtBottom(Stack<Integer> stack, int value) {
        if (stack.isEmpty()) {
            stack.push(value);
            return;
        }

        int temp = stack.pop();
        insertAtBottom(stack, value);
        stack.push(temp);
    }

    static void reverse(Stack<Integer> stack) {
        if (stack.isEmpty()) {
            return;
        }

        int temp = stack.pop();
        reverse(stack);
        insertAtBottom(stack, temp);
    }

    static void readStack(Scanner sc, Stack<Integer> stack, int n) {
        if (n == 0) {
            return;
        }

        stack.push(sc.nextInt());
        readStack(sc, stack, n - 1);
    }

    static void printStack(Stack<Integer> stack) {
        if (stack.isEmpty()) {
            return;
        }

        System.out.print(stack.pop() + " ");
        printStack(stack);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Stack<Integer> stack = new Stack<>();

        readStack(sc, stack, n);
        printStack(stack);

        sc.close();
    }
}
