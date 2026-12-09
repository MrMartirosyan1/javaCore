package homework.dynamicarray;

public class DynamicArrayDemo {

    public static void main(String[] args) {

        DynamicArray da = new DynamicArray();
        for (int i = 1; i <= 5; i++) {
            da.add(i);
        }
        da.print();

        DynamicArray da2 = new DynamicArray();
        for (int i = 1; i <= 15; i++) {
            da2.add(i);
        }
        da2.print();

        DynamicArray da3 = new DynamicArray();
        for (int i = 1; i <= 25; i++) {
            da3.add(i);
        }
        da3.print();

        System.out.println(da3.getByIndex(0));    // 1
        System.out.println(da3.getByIndex(24));   // 25
        System.out.println(da3.getByIndex(-1));   // -1
        System.out.println(da3.getByIndex(100));  // -1

        DynamicArray empty = new DynamicArray();
        System.out.println(empty.getByIndex(0));  // -1
    }
}
