import davaleba3.*;

void main() {
    Product[] products = {
            new Milk(6, "15.12.2026", 0.95),
            new Cake(15, "30.12.2026", 2.4),
            new Sandwich(8, "21.12.2026", 30.48)
    };

    Store store = new Store(products);
}