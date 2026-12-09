package lesson6;

public class BoxDemo3 {
    static class Box {
        double width, height, depth;

        Box(double width, double height, double depth) {
            this.width = width;
            this.height = height;
            this.depth = depth;
        }

        Box(double side) {
            this(side, side, side);
        }

        double volume() {
            return width * height * depth;
        }
    }

    public static void main(String[] args) {
        Box a = new Box(3, 4, 5);
        Box cube = new Box(2);

        System.out.println("a = " + a.volume());
        System.out.println("cube = " + cube.volume());
    }
}
