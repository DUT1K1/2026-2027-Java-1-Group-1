package exercise5;

public class Time {
    int hour;
    int minute;
    int second;

    public Time(int hour, int minute, int second) {
        this.hour = hour;
        this.minute = minute;
        this.second = second;
    }

    public void printTime() {
//        System.out.println(hour + ":" + minute + ":" + second);
        System.out.printf("%02d:%02d:%02d", hour, minute, second);
    }
}
