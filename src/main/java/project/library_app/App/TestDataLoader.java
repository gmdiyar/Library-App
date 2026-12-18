package project.library_app.App;

import project.library_app.App.Cache.AppCache;
import project.library_app.App.Checkout.CheckoutLogic;
import project.library_app.App.Checkout.CheckoutRecord;
import project.library_app.App.Checkout.Patron;
import project.library_app.App.Medias.LibraryItem;

import java.time.LocalDate;

public class TestDataLoader {

    // Fills the app with patrons, loans, and holds so every feature has data to show
    public static void load() {
        LibraryItem nineteenEightyFour = AppCache.getIsbnIndex().get("9781234567019");
        LibraryItem hobbit = AppCache.getIsbnIndex().get("9781234567026");
        LibraryItem pride = AppCache.getIsbnIndex().get("9781234567033");
        LibraryItem animalFarm = AppCache.getIsbnIndex().get("9781234567040");
        LibraryItem timeMachine = AppCache.getIsbnIndex().get("9781234567057");
        LibraryItem gatsby = AppCache.getIsbnIndex().get("9781234567071");
        LibraryItem matrix = AppCache.getIsbnIndex().get("DVD-1001");
        LibraryItem casablanca = AppCache.getIsbnIndex().get("DVD-1002");
        LibraryItem jurassicPark = AppCache.getIsbnIndex().get("DVD-1003");
        LibraryItem dracula = AppCache.getIsbnIndex().get("AUD-2001");
        LibraryItem chessSet = AppCache.getIsbnIndex().get("MSC-3002");
        LibraryItem chromebook = AppCache.getIsbnIndex().get("MSC-3003");

        Patron ana = new Patron("Ana", "Lopez", 29, 1001);
        Patron ben = new Patron("Ben", "Carter", 41, 1002);
        Patron chloe = new Patron("Chloe", "Nguyen", 19, 1003);
        Patron david = new Patron("David", "Kim", 35, 1004);
        Patron emma = new Patron("Emma", "Brown", 62, 1005);
        Patron farah = new Patron("Farah", "Ali", 24, 1006);
        Patron george = new Patron("George", "Hill", 16, 1007);
        Patron hana = new Patron("Hana", "Sato", 50, 1008);

        ana.add();
        ben.add();
        chloe.add();
        david.add();
        emma.add();
        farah.add();
        george.add();
        hana.add();

        // Past loans get returned right away, they only add to checkout counts and history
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

        // Current loans, some of these are overdue for the overdue report
        loan(david, hobbit, 2);
        loan(ana, gatsby, 25);
        loan(farah, nineteenEightyFour, 3);
        loan(ben, casablanca, 12);
        loan(chloe, dracula, 1);
        loan(emma, pride, 40);
        loan(george, matrix, 5);
        loan(hana, chromebook, 12);
        loan(ben, timeMachine, 10);

        // Chloe ends up at the 3 hold limit
        CheckoutLogic.placeHold(chloe, hobbit);
        CheckoutLogic.placeHold(emma, hobbit);
        CheckoutLogic.placeHold(george, hobbit);
        CheckoutLogic.placeHold(hana, hobbit);
        CheckoutLogic.placeHold(ana, casablanca);
        CheckoutLogic.placeHold(chloe, casablanca);
        CheckoutLogic.placeHold(chloe, pride);

        System.out.println("Test data loaded");
    }

    // Checks out the item as if it was borrowed daysAgo days ago
    private static CheckoutRecord loan(Patron patron, LibraryItem item, int daysAgo) {
        return CheckoutLogic.checkout(patron, item, LocalDate.now().minusDays(daysAgo));
    }

    private static void pastLoan(Patron patron, LibraryItem item, int daysAgo) {
        CheckoutRecord record = loan(patron, item, daysAgo);
        CheckoutLogic.returnItem(record);
    }
}
