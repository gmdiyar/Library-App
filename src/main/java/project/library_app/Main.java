package project.library_app;

import project.library_app.App.Cache.AppCache;
import project.library_app.App.Checkout.CheckoutLogic;
import project.library_app.App.Checkout.CheckoutRecord;
import project.library_app.App.Checkout.Patron;
import project.library_app.App.Exceptions.*;
import project.library_app.App.Medias.*;
import project.library_app.App.TestDataLoader;
import project.library_app.Required.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        System.out.println("----------- Load Catalog: -----------");
        CatalogLoader.load("catalog.csv");

        System.out.println("----------- BST In-Order: -----------");
        for (LibraryItem item : AppCache.getTitleIndex().inorder()) {
            System.out.println(item.getTitle());
        }
        System.out.println("BST search The Hobbit: " + AppCache.getTitleIndex().search(new MiscItem("The Hobbit", "", 0, "")));
        System.out.println("Hash map get DVD-1002: " + AppCache.getIsbnIndex().get("DVD-1002"));

        System.out.println("----------- Load Patrons and Loans: -----------");
        TestDataLoader.load();

        System.out.println("----------- Bubble Sort By Checkout Count: -----------");
        List<LibraryItem> items = new ArrayList<>(AppCache.getCatalog());
        CatalogSort.bubbleSort(items, CatalogSort.BY_CHECKOUT_COUNT);
        for (LibraryItem item : items) {
            System.out.println(item.getTitle() + ": " + item.getUnitsLent());
        }

        System.out.println("----------- Merge Sort By Title: -----------");
        CatalogSort.mergeSort(items, CatalogSort.BY_TITLE);
        for (LibraryItem item : items) {
            System.out.println(item.getTitle());
        }

        System.out.println("----------- Searching: -----------");
        System.out.println("Binary search Casablanca: " + CatalogSort.binarySearch(items, "Casablanca"));
        System.out.println("Binary search Moby Dick: " + CatalogSort.binarySearch(items, "Moby Dick"));

        List<LibraryItem> results = new ArrayList<>();
        CatalogSort.prefixSearch(items, "The", 0, results);
        System.out.println("Titles starting with The:");
        for (LibraryItem item : results) {
            System.out.println(item.getTitle());
        }

        System.out.println("----------- Checkouts and Holds: -----------");
        Patron ana = AppCache.getPatrons().get(0);
        Patron ben = AppCache.getPatrons().get(1);
        Patron chloe = AppCache.getPatrons().get(2);
        Patron david = AppCache.getPatrons().get(3);
        Patron farah = AppCache.getPatrons().get(5);
        LibraryItem metropolis = AppCache.getIsbnIndex().get("DVD-1004");

        CheckoutRecord record = CheckoutLogic.checkout(ana, metropolis, LocalDate.now());
        System.out.println("Checked out: " + record);

        CheckoutLogic.placeHold(david, metropolis);
        CheckoutLogic.placeHold(farah, metropolis);
        CheckoutLogic.placeHold(ben, metropolis);

        System.out.println("Hold queue:");
        for (Patron patron : metropolis.getHolds()) {
            System.out.println(patron);
        }

        System.out.println("Returned, next in queue: " + CheckoutLogic.returnItem(record));
        System.out.println("Hold queue after return:");
        for (Patron patron : metropolis.getHolds()) {
            System.out.println(patron);
        }

        System.out.println("----------- Due Dates: -----------");
        FollowUpQueue.print(AppCache.getLoans());

        CatalogReports.printReports();

        System.out.println("----------- Exceptions: -----------");
        try {
            CheckoutLogic.checkout(ana, metropolis, LocalDate.now());
        } catch (ItemNotAvailableException e) {
            System.out.println("Caught: " + e);
        }

        try {
            AppCache.addToCatalog(new Book("Dune", new Author("Frank Herbert", 1920), "123", 1965));
        } catch (InvalidISBNException e) {
            System.out.println("Caught: " + e);
        }

        try {
            CheckoutLogic.placeHold(chloe, metropolis);
        } catch (HoldLimitExceededException e) {
            System.out.println("Caught: " + e);
        }

        try {
            ana.getHistory().push(record);
        } catch (HistoryFullException e) {
            System.out.println("Caught: " + e);
        }
    }
}
