public class Car {
    public String model;
    public static int carCount;
    private static String something;

    public Car() {
        carCount++;
        something = "asdsadf";
    }

    public static void giveClassInfo() {
        System.out.println("ეს არის მანქანის კლასი და რავი ითვლის რამდენი მანქანის ობიექტი შექმნილა.");
    }

    public void print() {
        giveClassInfo();
    }

    public void useHorn() {
        System.out.println("Honk!!!");
    }

    public void useHorn(int numberOfTimes) {
        for (int i = 0; i < numberOfTimes; i++) {
            System.out.println("Honk!!!");
        }
    }
}
