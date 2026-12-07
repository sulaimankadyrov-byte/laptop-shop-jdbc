import java.util.List;

public class Main {
    public static void main(String[] args) {
        LaptopRepository repository = new LaptopRepository();
        repository.createTable();
        repository.deleteAll();

        System.out.println("--- Insert ---");
        repository.save(new GamingLaptop(1, "ROG Strix", 1500, 5, "RTX 4060", 144));
        repository.save(new OfficeLaptop(2, "ThinkBook", 800, 8, 10, true));
        repository.save(new Ultrabook(3, "MacBook Air", 1200, 6, 1.2, 13.6));
        repository.save(new GamingLaptop(4, "Legion 5", 1300, 4, "RTX 4050", 120));
        repository.save(new OfficeLaptop(5, "IdeaPad", 600, 10, 8, false));
        System.out.println("Rows in table: " + repository.count());

        System.out.println("--- Select all ---");
        for (Product p : repository.findAll()) {
            System.out.println(p.getId() + " | " + p.getName() + " | " + p.getCategory()
                    + " | " + p.getPrice() + " | qty " + p.getQuantity());
        }

        System.out.println("--- Select with conditions ---");
        Product found = repository.findById(2);
        if (found != null) {
            System.out.println("Found by id 2: " + found.getName());
        }
        printNames("Gaming laptops", repository.findByCategory("Gaming laptop"));
        printNames("Price up to 1000", repository.findByMaxPrice(1000));

        System.out.println("--- Update and delete ---");
        System.out.println("Updated rows: " + repository.updatePrice(2, 750));
        System.out.println("ThinkBook price now: " + repository.findById(2).getPrice());
        System.out.println("Deleted rows: " + repository.delete(4));
        System.out.println("Rows in table: " + repository.count());

        System.out.println("--- Objects restored from database ---");
        for (Product p : repository.findAll()) {
            System.out.println(p.getName() + " is " + p.getClass().getSimpleName()
                    + ", final price " + p.calculateFinalPrice());
        }
        System.out.println("Stock value (SQL SUM): " + repository.getTotalStockValue());

        System.out.println("--- Duplicate id test ---");
        repository.save(new Ultrabook(1, "Duplicate", 1000, 1, 1.3, 14));
    }

    private static void printNames(String title, List<Product> products) {
        StringBuilder text = new StringBuilder();
        for (Product product : products) {
            if (text.length() > 0) {
                text.append(", ");
            }
            text.append(product.getName());
        }
        System.out.println(title + ": " + text);
    }
}
