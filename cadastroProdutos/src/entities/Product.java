package entities;

public class Product {
    private int id;
    private String name;
    private double price;

    public double getPrice() {
        return price;
    }

    public int getId() {
        return id;
    }

    public Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;

    }

        public void aumentarPreco (double percentual) {



            price += price * (percentual/100);





    }
    @Override
    public String toString() {
        return id + ", " + name + ", " + price;
    }


}
