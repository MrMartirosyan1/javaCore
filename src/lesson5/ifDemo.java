package lesson5;

public class ifDemo {
        public static void main(String[] args) {
            int score = 72;

            if (score >= 90) {
                System.out.println("Grade: A");
            } else if (score >= 75) {
                System.out.println("Grade: B");
            } else if (score >= 60) {
                System.out.println("Grade: C");
            } else {
                System.out.println("Grade: F");
            }

            // ներդրված if
            int age = 20;
            boolean hasTicket = true;
            if (age >= 18) {
                if (hasTicket) {
                    System.out.println("Welcome in!");
                } else {
                    System.out.println("Buy a ticket first.");
                }
            }
        }
    }

