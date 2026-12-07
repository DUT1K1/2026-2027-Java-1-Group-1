void main() {
    Car car1 = new Car();
    System.out.println(car1.model);
//    System.out.println(Car.model); //es problemaa

    System.out.println(Car.carCount);


    Car[] cars = new Car[10000000];
    for (int i = 0; i < 1500; i++) {
        cars[i] = new Car();
    }

    System.out.println(Car.carCount);

//    System.out.println(Math.PI = 15);

//    Car.giveClassInfo();
//    car1.print();
//
//    Math.sqrt(15);
//    Math.pow(15, 3);

    car1.useHorn();
    System.out.println("_____________________________________");
    car1.useHorn(15);
}
