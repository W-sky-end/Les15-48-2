import java.util.Objects;

public class Books implements Comparable{
    private String author;
    private String title;
    private int age;
    private int price;

    public Books(String author, String title, int age, int price) {
        this.author = author;
        this.title = title;
        this.age = age;
        if(this.age < 0) System.out.println("Invalid Age");
        this.price = price;
        if(this.price < 0) System.out.println("Invalid Price");

    }

    @Override
    public int compareTo(Books o) {
        int compare = this.author.compareTo(o.author);
        if(compare == 0){
            return this.title.compareTo(o.title);
        }else if(this.title.compareTo(o.title) == 0){
            return this.age - o.age;
        }
        return compare;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Books books = (Books) o;
        return age == books.age  && Objects.equals(author, books.author) && Objects.equals(title, books.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(author, title, age, price);
    }

    @Override
    public String toString() {
        return "Books : " +
                "\nauthor : " + author +
                "\ntitle : " + title +
                "\nage : " + age +
                "\nprice : " + price +
                "\n------------------";
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }
}
