import java.util.Objects;

public class Product implements Comparable<Product> {
    private String article;
    private String name;
    private double price;

    public Product() {
        this.article = "";
        this.name = "";
        this.price = 0.0;
    }

    public Product(String article, String name, double price) {
        this.article = article;
        this.name = name;
        this.price = price;
    }

    public String getArticle() { return article; }
    public void setArticle(String article) { this.article = article; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public int compareTo(Product other) {
        return this.name.compareToIgnoreCase(other.name);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Product)) return false;
        Product product = (Product) o;
        return Objects.equals(article, product.article);
    }

    @Override
    public int hashCode() {
        return Objects.hash(article);
    }

    @Override
    public String toString() {
        return "Product{" +
                "article='" + article + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
