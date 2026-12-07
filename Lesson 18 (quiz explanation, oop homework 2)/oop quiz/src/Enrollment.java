public class Enrollment {
    private static int count = 0;
    private final int number;
    private String name;

    public Enrollment(String name) {
        this.name = name;
        count++;
        number = count;
    }

    public int getNumber() {
        return number;
    }

    public String getName() {
        return name;
    }

    public static int getTotalEnrollments() {
        return count;
    }
}
