package project.library_app.Required;

import project.library_app.App.Cache.AppCache;
import project.library_app.App.Checkout.CheckoutRecord;
import project.library_app.App.Medias.Book;
import project.library_app.App.Medias.LibraryItem;

import java.util.HashSet;
import java.util.List;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class CatalogReports {

    public static void printReports() {
        printTop5();
        printByAuthor();
        printOverdue();
        printAvailable();
    }

    public static void printTop5() {
        System.out.println("----------- Top 5 Most Checked Out: -----------");
        AppCache.getCatalog().stream()
                .sorted(CatalogSort.BY_CHECKOUT_COUNT)
                .limit(5)
                .forEach(item -> System.out.println(item.getTitle() + ": " + item.getUnitsLent()));
    }

    public static void printByAuthor() {
        System.out.println("----------- Books By Author: -----------");
        TreeMap<String, List<String>> authors = AppCache.getBooks().stream()
                .collect(Collectors.groupingBy(Book::getAuthor, TreeMap::new,
                        Collectors.mapping(Book::getTitle, Collectors.toList())));
        authors.forEach((author, titles) -> System.out.println(author + ": " + titles));
    }

    public static void printOverdue() {
        System.out.println("----------- Patrons With Overdue Items: -----------");
        AppCache.getLoans().stream()
                .filter(r -> r.getDaysUntilDue() < 0)
                .sorted(CheckoutRecord.BY_DUE_DATE)
                .forEach(r -> System.out.println(r.getPatron() + ": " + r.getItem().getTitle()
                        + ", " + -r.getDaysUntilDue() + " days overdue"));
    }

    public static void printAvailable() {
        System.out.println("----------- Available Items: -----------");
        HashSet<LibraryItem> checkedOut = AppCache.getLoans().stream()
                .map(r -> r.getItem())
                .collect(Collectors.toCollection(HashSet::new));
        AppCache.getCatalog().stream()
                .filter(item -> !checkedOut.contains(item))
                .forEach(item -> System.out.println(item.getTitle()));
    }
}
