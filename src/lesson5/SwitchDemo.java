package lesson5;

public class SwitchDemo {
        public static void main(String[] args) {
            int day = 3;
            switch (day) {
                case 1: System.out.println("Monday"); break;
                case 2: System.out.println("Tuesday"); break;
                case 3: System.out.println("Wednesday"); break;
                default: System.out.println("Other day");
            }

            int month = 4;
            switch (month) {
                case 12: case 1: case 2:
                    System.out.println("Winter"); break;
                case 3: case 4: case 5:
                    System.out.println("Spring"); break;
                default:
                    System.out.println("Summer or autumn");
            }

            String cmd = "stop";
            switch (cmd) {
                case "go":   System.out.println("Going");    break;
                case "stop": System.out.println("Stopping"); break;
                default:     System.out.println("Unknown");
            }
        }
    }

