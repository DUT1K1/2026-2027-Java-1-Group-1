public class Parcel {
    private int weightKg;

    public Parcel(int weightKg) {
        this.weightKg = weightKg;
    }

    public int deliveryCost() {
        return 4 + weightKg * 2;
    }

    public int deliveryCost(boolean express) {
        int cost = deliveryCost();
        if (express) {
            cost += 5;
        }
        return cost;
    }
}
