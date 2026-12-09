package lesson6;

public class BoxDemo2 {
    static class Box {
        double width, height, depth;

        double volume() {
            return width * height * depth;
        }

        void setDim(double w, double h, double d) {
            width = w;
            height = h;
            depth = d;
        }
    }

    public static void main(String[] args) {
        Box b1 = new Box();
        Box b2 = new Box();

        b1.setDim(3, 4, 5);
        b2.setDim(2, 2, 2);

        System.out.println("b1 volume = " + b1.volume());
        System.out.println("b2 volume = " + b2.volume());
    }
}

