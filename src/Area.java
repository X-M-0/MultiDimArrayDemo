public class Area {
    public static int calculateArea(int side) {
        return side * side;
    }
    public static int calculateArea(int length, int width) {
        return length * width;
    }
    public static double calculateArea(double side) {
        return side * side;
    }
    public static double calculateArea(double length, double width) {
        return length * width;
    }
    public static void main(String[] args) {
        int squareIntArea = calculateArea(5);
        int rectangleIntArea = calculateArea(4, 6);
        double squareDoubleArea = calculateArea(2.5);
        double rectangleDoubleArea = calculateArea(3.2, 4.8);

        System.out.println("整数类型正方形面积: " + squareIntArea);
        System.out.println("整数类型长方形面积: " + rectangleIntArea);
        System.out.println("双精度类型正方形面积: " + squareDoubleArea);
        System.out.println("双精度类型长方形面积: " + rectangleDoubleArea);
    }
}
