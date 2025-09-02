import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Logic logic = new Logic();

        // твои тестовые данные
        Books firstBook  = new Books("Mia",  "How destroyed mind",    2025, 100);
        Books secondBook = new Books("Wsky", "How protected from Mia", 2025,   0);
        logic.log(firstBook);
        logic.log(secondBook);

        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Add a new book:");
            logic.addBookInteractive(sc);
        }

        logic.printAllSorted();
    }
}
