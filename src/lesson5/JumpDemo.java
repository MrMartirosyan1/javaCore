package lesson5;

public class JumpDemo {
        static int square(int x) {
            return x * x;
        }

        public static void main(String[] args) {
            for (int i = 0; i < 10; i++) {
                if (i == 4) break;
                System.out.print(i + " ");
            }
            System.out.println();

            for (int i = 0; i < 10; i++) {
                if (i % 2 == 0) continue;
                System.out.print(i + " ");
            }
            System.out.println();

            outer:
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (i == 1 && j == 1) break outer;
                    System.out.println("i=" + i + " j=" + j);
                }
            }

            System.out.println("square(7) = " + square(7));
        }
    }

