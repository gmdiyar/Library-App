package project.library_app;

import project.library_app.App.Cache.AppCache;
import project.library_app.App.Checkout.CheckoutLogic;
import project.library_app.App.Checkout.CheckoutRecord;
import project.library_app.App.Checkout.Patron;
import project.library_app.App.Exceptions.*;
import project.library_app.App.MediaEntryLogic;
import project.library_app.App.Medias.*;
import project.library_app.App.TestDataLoader;
import project.library_app.Required.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Reflection

// Throughout this project, I noticed a pattern in the increase of complexity
// that I have noticed while working on other projects in the past. There seems
// to be an almost exponential rise in the complexity of a system as it grows.
// For example, when starting the project, any file I added was almost
// self-contained in a sense. That is to say that it could have been minimally
// connected to the main function as well as all the other already defined
// functions in the program. Towards the middle to end of the program, however,
// adding even a simple function to any part of the system proved extremely
// daunting. The reason for this was that any useful feature that is to be added
// has to not only work in its own right, but also support and be supported by
// the rest of the system. That made it so that any thought of improving the
// program near its completion was met with hesitation and considerable
// forethought.
//
// Another difficulty of this project for me was getting used to an event-driven
// program as opposed to a procedural one. I have worked with JavaFX in the past
// which helped me greatly in setting up the GUI part of the program. I find the
// event and response flow of execution very satisfying and practical, which is
// why I like to program GUI driven applications. Apart from connecting GUI
// elements to the actual Java functions, the programming was almost identical
// to what I was doing the entire semester. For almost every feature, I firstly
// wrote the class that was required, then simply called it from the main JavaFX
// controller whenever a button was pressed. It was through an action listener
// which is very similar to how JavaScript handles events. This similarity
// helped me with the transition since I have programmed in JavaScript in the
// past.
//
// A design choice I would revisit if I were to start this project over would be
// to add a type of console for media entries. The reason for this is that the
// process of adding a media entry to the catalogue is currently cumbersome and
// not as robust as it could be. The user needs to click a drop-down menu in
// order to change the type of media that they would like to enter, and that
// could be done in a way that allows them to stay on the same menu instead.
// Additionally, the way I designed the media-entry section requires the left
// menu to be repopulated with all the JavaFX, which costs time.
//
// In my case, Part A grew from Weeks 2-4, B from 5, 8, and 11, C from 10-11, D from 12, E
// from 7, F from 13-14, G from 9, H from 5, and I from 6.
//
// Overall, the entire process was incredibly rewarding. One of the biggest
// reasons I love programming is the way it forces the programmer to think both
// analytically, logically, and creatively, which this project gave me plenty of
// practice in.

public class Capstone_Giyash {

    public static void main(String[] args) {

        // Part H: load the catalog from the CSV, this also builds both indexes
        System.out.println("----------- Load Catalog: -----------");
        CatalogLoader.load("catalog.csv");

        // Part F: BST and hash map indexes
        System.out.println("----------- BST In-Order: -----------");
        for (LibraryItem item : AppCache.getTitleIndex().inorder()) {
            System.out.println(item.getTitle());
        }
        System.out.println("BST search The Hobbit: " + AppCache.getTitleIndex().search(new MiscItem("The Hobbit", "", 0, "")));
        System.out.println("Hash map get DVD-1002: " + AppCache.getIsbnIndex().get("DVD-1002"));

        System.out.println("----------- Load Patrons and Loans: -----------");
        TestDataLoader.load();

        // Part E: sorting and searching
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

        // Part I: recursive prefix search
        List<LibraryItem> results = new ArrayList<>();
        CatalogSort.prefixSearch(items, "The", 0, results);
        System.out.println("Titles starting with The:");
        for (LibraryItem item : results) {
            System.out.println(item.getTitle());
        }

        // Part C: three patrons on hold, then the return dequeues the first one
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

        // Part D: due date priority queue
        System.out.println("----------- Due Dates: -----------");
        FollowUpQueue.print(AppCache.getLoans());

        // Part G: stream reports
        CatalogReports.printReports();

        // Part A: instanceof check for Renewable
        System.out.println("----------- Renewable: -----------");
        System.out.println(AppCache.getBooks().get(0).getTitle() + " renewed: " + MediaEntryLogic.renewItem(AppCache.getBooks().get(0)));
        System.out.println(AppCache.getDVDs().get(0).getTitle() + " renewed: " + MediaEntryLogic.renewItem(AppCache.getDVDs().get(0)));

        // Part H: custom exceptions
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
            // Part B: Ana's history is already at capacity
            ana.getHistory().push(record);
        } catch (HistoryFullException e) {
            System.out.println("Caught: " + e);
        }
    }
}
