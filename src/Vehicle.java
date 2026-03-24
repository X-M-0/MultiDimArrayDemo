public class Vehicle {
    protected String brand = "Ford";

    public void honk() {
        System.out.println("Tuut, tuut!");
    }
}
class Carl extends Vehicle {
    private String modelName = "Mustang";

    public static void main(String[] args) {
        Carl myCar = new Carl();
        myCar.honk();
        System.out.println(myCar.brand + " " + myCar.modelName);
    }
}
