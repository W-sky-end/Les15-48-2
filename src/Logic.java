import java.util.*;

public class Logic {
    public Set<Books> books = new HashSet<>();
    private Map<String, List<Books>> byAuthor = new HashMap<>();
    private Map<Integer, List<Books>> byYear = new HashMap<>();

    public void log(Books book) {
        // добавляем только если это реально новая книга
        if (books.add(book)) {
            byAuthor.computeIfAbsent(book.getAuthor(), k -> new ArrayList<>()).add(book);
            byYear.computeIfAbsent(book.getAge(),    k -> new ArrayList<>()).add(book);
        } else {
            System.out.println("⚠ Такая книга уже есть: " + book.getTitle() + " — " + book.getAuthor());
        }
    }


    public void addBookInteractive(Scanner sc) {
        System.out.print("Author: ");
        String author = readNonEmpty(sc);

        System.out.print("Title: ");
        String title = readNonEmpty(sc);

        System.out.print("Year: ");
        int year = readPositiveInt(sc);

        System.out.print("Price: ");
        int price = readNonNegativeInt(sc);

        Books b = new Books(author, title, year, price);
        log(b);
        System.out.println("Added: " + b.getTitle() + " — " + b.getAuthor());
    }


    public void printAllSorted() {
        List<Books> list = new ArrayList<>(books);
        Collections.sort(list, (a,b) -> a.compareTo(b));
        System.out.println("\n=== LIBRARY ===");
        list.forEach(System.out::println);
    }


    private String readNonEmpty(Scanner sc) {
        while (true) {
            String s = sc.nextLine().trim();
            if (!s.isEmpty()) return s;
            System.out.print("Пусто. Повтори: ");
        }
    }
    private int readPositiveInt(Scanner sc) {
        while (true) {
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                if (v > 0) return v;
            } catch (NumberFormatException ignored) {}
            System.out.print("Нужно целое > 0. Повтори: ");
        }
    }
    private int readNonNegativeInt(Scanner sc) {
        while (true) {
            try {
                int v = Integer.parseInt(sc.nextLine().trim());
                if (v >= 0) return v;
            } catch (NumberFormatException ignored) {}
            System.out.print("Нужно целое ≥ 0. Повтори: ");
        }
    }

    public Set<Books> getBooks() {
        return books;
    }

    public void setBooks(Set<Books> books) {
        this.books = books;
    }

    public Map<String, List<Books>> getByAuthor() {
        return byAuthor;
    }

    public void setByAuthor(Map<String, List<Books>> byAuthor) {
        this.byAuthor = byAuthor;
    }

    public Map<Integer, List<Books>> getByYear() {
        return byYear;
    }

    public void setByYear(Map<Integer, List<Books>> byYear) {
        this.byYear = byYear;
    }
}
