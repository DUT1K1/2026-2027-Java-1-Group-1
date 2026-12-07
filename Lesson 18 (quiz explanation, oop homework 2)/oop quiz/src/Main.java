public class Main {
    void main() {
        // 1) ბ
        // 2) დ
        // 3) ა
        // 4) გ
        // 5) ბ

//    CinemaTicket c1 = new CinemaTicket("Hunger Games", 5, 17);
//    CinemaTicket c2 = new CinemaTicket("Clayface", 9);
//    c1.printInfo();
//    c2.printInfo();

//    DeskLamp d1 = new DeskLamp();
//    DeskLamp d2 = new DeskLamp();
//    d1.setBrightness(100);
//    System.out.println(d1.getBrightness());
//    d1.setBrightness(120);
//    System.out.println(d1.getBrightness());
//    System.out.println(d2.getBrightness());

//    Parcel parcel = new Parcel(3);
//    System.out.println(parcel.deliveryCost());
//    System.out.println(parcel.deliveryCost(false));
//    System.out.println(parcel.deliveryCost(true));

//    Enrollment e1 = new Enrollment("e1");
//    System.out.println(e1.getNumber());
//    System.out.println(e1.getName());
//    Enrollment e2 = new Enrollment("e2");
//    System.out.println(e2.getNumber());
//    System.out.println(e2.getName());
//    Enrollment e3 = new Enrollment("e3");
//    System.out.println(e3.getNumber());
//    System.out.println(e3.getName());
//    System.out.println(Enrollment.getTotalEnrollments());

//        Runner[] runners = {
//                new Runner("r1", 62),
//                new Runner("r2", 55),
//                new Runner("r3", 55),
//                new Runner("r4", 58),
//        };
//        Runner fastest = findFastest(runners);
//        System.out.println(fastest.getName() + " " + fastest.getTimeSeconds());
//        System.out.println(findFastest(new Runner[0]));


        GiftCard data = new GiftCard(150);
        GiftCard mirza = new GiftCard(30);

        mirza.lock();
        System.out.println(data.transferTo(mirza, 30));
        System.out.println(data);
        System.out.println(mirza);
        mirza.unlock();
        System.out.println(data.transferTo(mirza, 30));
        System.out.println(data);
        System.out.println(mirza);
        System.out.println(data.transferTo(mirza, 101));
    }

    public static Runner findFastest(Runner[] runners) {
        if (runners.length == 0) {
            return null;
        }

        Runner fastest = runners[0];
        for (Runner runner : runners) {
            if (runner.getTimeSeconds() < fastest.getTimeSeconds()) {
                fastest = runner;
            }
        }
        return fastest;
    }
}