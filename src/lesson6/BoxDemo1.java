package lesson6;

public class BoxDemo1 {
    static class Box {
        double width;
        double height;
        double depth;
    }

    public static void main(String[] args) {
        Box b = new Box();
        b.width = 3;
        b.height = 4;
        b.depth = 5;

        double volume = b.width * b.height * b.depth;
        System.out.println("Volume = " + volume);
    }
}

