public class Product {

    private int id;
    private String name;
    private String category;
    private double price;
    private String description;
    private String imagePath;

    public Product(int id, String name, String category,
                   double price, String description, String imagePath) {

        this.id = id;
        this.name = name;
        this.category = category;
        this.price = price;
        this.description = description;
        this.imagePath = imagePath;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public String getImagePath() {
        return imagePath;
    }

    @Override
    public String toString() {
        return name + " - Rs. " + price;
    }
}