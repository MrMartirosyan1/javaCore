package lesson6;


public class RefDemo {
    static class Counter {
        int value;
    }

    public static void main(String[] args) {
        Counter c1 = new Counter();
        c1.value = 10;

        Counter c2 = c1;
        c2.value = 99;

        System.out.println(c1.value);

        c1 = null;
        System.out.println(c2.value);
    }
}
