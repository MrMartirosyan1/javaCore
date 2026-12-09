package lesson5;

public class LoopsDemo {
        public static void main(String[] args) {
            int n = 5;
            while (n > 0) {
                System.out.print(n + " ");
                n--;
            }
            System.out.println();

            int k = 0;
            do {
                System.out.print("k=" + k + " ");
                k++;
            } while (k < 3);
            System.out.println();

            int sum = 0;
            for (int i = 1; i <= 10; i++) {
                sum += i;
            }
            System.out.println("Sum 1..10 = " + sum);

            for (int a = 0, b = 10; a < b; a++, b--) {
                System.out.println("a=" + a + " b=" + b);
            }

            int[] nums = {4, 8, 15, 16, 23, 42};
            int total = 0;
            for (int x : nums) {
                total += x;
            }
            System.out.println("Total = " + total);

            for (int i = 1; i <= 3; i++) {
                for (int j = 1; j <= 3; j++) {
                    System.out.print(i * j + "\t");
                }
                System.out.println();
            }
        }
    }

