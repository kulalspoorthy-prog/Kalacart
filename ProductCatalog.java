import java.util.ArrayList;

public class ProductCatalog {

    public static ArrayList<Product> products = new ArrayList<>();

    static {

        products.add(new Product(
                1, "Clay Pot", "Pottery", 450,
                "Handcrafted decorative clay pot",
                "src/images/claypot.jpg"));

        products.add(new Product(
                2, "Wooden Craft", "Handicrafts", 600,
                "Traditional wooden art",
                "src/images/wooden.jpg"));

        products.add(new Product(
                3, "Handmade Earrings", "Jewellery", 250,
                "Beautiful handmade earrings",
                "src/images/earrings.jpg"));

        products.add(new Product(
                4, "Art Painting", "Paintings", 800,
                "Handmade canvas painting",
                "src/images/painting.jpg"));

        products.add(new Product(
                5, "Decorative Vase", "Pottery", 550,
                "Artistic decorative vase",
                "src/images/vase.jpg"));

        products.add(new Product(
                6, "Bamboo Basket", "Handicrafts", 350,
                "Handmade bamboo basket",
                "src/images/basket.jpg"));

        products.add(new Product(
                7, "Beaded Necklace", "Jewellery", 400,
                "Handcrafted bead necklace",
                "src/images/necklace.jpg"));

        products.add(new Product(
                8, "Nature Painting", "Paintings", 1000,
                "Nature inspired artwork",
                "src/images/nature.jpg"));
    }
}