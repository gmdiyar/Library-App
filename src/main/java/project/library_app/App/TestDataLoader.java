package project.library_app.App;

import project.library_app.App.Cache.AppCache;
import project.library_app.App.Checkout.CheckoutLogic;
import project.library_app.App.Checkout.Patron;
import project.library_app.App.Medias.*;

import java.time.LocalDate;

public class TestDataLoader {

    private static boolean loaded = false;

    public static void load() {
        if (loaded) {
            System.out.println("Test data is already loaded.");
            return;
        }
        loaded = true;

        Author tolkien = author("J.R.R. Tolkien", 1892);
        Author orwell = author("George Orwell", 1903);
        Author austen = author("Jane Austen", 1775);
        Author fitzgerald = author("F. Scott Fitzgerald", 1896);
        Author wells = author("H.G. Wells", 1866);

        Book nineteenEightyFour = book("Nineteen Eighty-Four", orwell, "9781234567019", 1949);
        Book hobbit = book("The Hobbit", tolkien, "9781234567026", 1937);
        Book pride = book("Pride and Prejudice", austen, "9781234567033", 1813);
        Book animalFarm = book("Animal Farm", orwell, "9781234567040", 1945);
        Book timeMachine = book("The Time Machine", wells, "9781234567057", 1895);
        book("Emma", austen, "9781234567064", 1815);
        Book gatsby = book("The Great Gatsby", fitzgerald, "9781234567071", 1925);
        book("The Fellowship of the Ring", tolkien, "9781234567088", 1954);
        book("The War of the Worlds", wells, "9781234567095", 1898);
        book("Sense and Sensibility", austen, "9781234567101", 1811);

        DVD matrix = dvd("The Matrix", "DVD-1001", 1999, 136);
        DVD casablanca = dvd("Casablanca", "DVD-1002", 1942, 102);
        DVD jurassicPark = dvd("Jurassic Park", "DVD-1003", 1993, 127);
        dvd("Metropolis", "DVD-1004", 1927, 153);

        AudioBook dracula = audio("Dracula", "AUD-2001", 1897, "Sam Reed");
        audio("Frankenstein", "AUD-2002", 1818, "Ivy Moore");
        audio("Treasure Island", "AUD-2003", 1883, "Tom Hale");

        misc("National Geographic - March", "MSC-3001", 2024, "Magazine");
        MiscItem chessSet = misc("Chess Set", "MSC-3002", 2020, "Board Game");
        MiscItem chromebook = misc("Chromebook #3", "MSC-3003", 2023, "Laptop");

        Patron ana = patron("Ana", "Lopez", 29, 1001);
        Patron ben = patron("Ben", "Carter", 41, 1002);
        Patron chloe = patron("Chloe", "Nguyen", 19, 1003);
        Patron david = patron("David", "Kim", 35, 1004);
        Patron emma = patron("Emma", "Brown", 62, 1005);
        Patron farah = patron("Farah", "Ali", 24, 1006);
        Patron george = patron("George", "Hill", 16, 1007);
        Patron hana = patron("Hana", "Sato", 50, 1008);

        pastLoan(ben, hobbit, 120);
        pastLoan(chloe, hobbit, 100);
        pastLoan(ana, nineteenEightyFour, 90);
        pastLoan(ana, animalFarm, 80);
        pastLoan(hana, pride, 75);
        pastLoan(ana, hobbit, 70);
        pastLoan(ana, casablanca, 60);
        pastLoan(emma, nineteenEightyFour, 60);
        pastLoan(ana, dracula, 50);
        pastLoan(david, matrix, 45);
        pastLoan(george, jurassicPark, 40);
        pastLoan(ben, matrix, 30);
        pastLoan(chloe, chessSet, 20);

        loan(david, hobbit, 2);
        loan(ana, gatsby, 25);
        loan(farah, nineteenEightyFour, 3);
        loan(ben, casablanca, 12);
        loan(chloe, dracula, 1);
        loan(emma, pride, 40);
        loan(george, matrix, 5);
        loan(hana, chromebook, 12);
        loan(ben, timeMachine, 10);

        CheckoutLogic.placeHold(chloe, hobbit);
        CheckoutLogic.placeHold(emma, hobbit);
        CheckoutLogic.placeHold(george, hobbit);
        CheckoutLogic.placeHold(hana, hobbit);
        CheckoutLogic.placeHold(ana, casablanca);
        CheckoutLogic.placeHold(chloe, casablanca);
        CheckoutLogic.placeHold(chloe, pride);

        System.out.println("Test data loaded: " + AppCache.getCatalog().size() + " items, "
                + AppCache.getAuthors().size() + " authors, " + AppCache.getPatrons().size() + " patrons, "
                + AppCache.getLoans().size() + " active loans.");
        System.out.println("Holds on " + hobbit.getTitle() + ": " + hobbit.getHolds());
    }

    private static Author author(String name, int birthYear) {
        Author author = new Author(name, birthYear);
        AppCache.getAuthors().add(author);
        return author;
    }

    private static Book book(String title, Author author, String isbn, int year) {
        Book book = new Book(title, author, isbn, year);
        AppCache.getBooks().add(book);
        AppCache.getCatalog().add(book);
        return book;
    }

    private static DVD dvd(String title, String id, int year, int runTime) {
        DVD dvd = new DVD(title, id, year, runTime);
        AppCache.getDVDs().add(dvd);
        AppCache.getCatalog().add(dvd);
        return dvd;
    }

    private static AudioBook audio(String title, String id, int year, String narrator) {
        AudioBook audioBook = new AudioBook(title, id, year, narrator);
        AppCache.getAudiobooks().add(audioBook);
        AppCache.getCatalog().add(audioBook);
        return audioBook;
    }

    private static MiscItem misc(String title, String id, int year, String type) {
        MiscItem miscItem = new MiscItem(title, id, year, type);
        AppCache.getMiscitems().add(miscItem);
        AppCache.getCatalog().add(miscItem);
        return miscItem;
    }

    private static Patron patron(String first, String last, int age, int id) {
        Patron patron = new Patron(first, last, age, id);
        AppCache.getPatrons().add(patron);
        return patron;
    }

    private static void loan(Patron patron, LibraryItem item, int daysAgo) {
        CheckoutLogic.checkout(patron, item, LocalDate.now().minusDays(daysAgo));
    }

    private static void pastLoan(Patron patron, LibraryItem item, int daysAgo) {
        CheckoutLogic.returnItem(CheckoutLogic.checkout(patron, item, LocalDate.now().minusDays(daysAgo)));
    }
}
