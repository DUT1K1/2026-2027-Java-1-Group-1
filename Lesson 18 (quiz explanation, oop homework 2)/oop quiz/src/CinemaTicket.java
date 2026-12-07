public class CinemaTicket {
    private String title;
    private int row;
    private int price;

    public CinemaTicket(String title, int row, int price) {
        this.title = title;
        this.row = row;
        this.price = price;
    }

    public CinemaTicket(String title, int row) {
//        this(title, row, 10);
        this.title = title;
        this.row = row;
        this.price = 10;
    }

    public void printInfo() {
        System.out.println(title + ", რიგი: " + row + ", " + price + " ლარი.");
    }

}
