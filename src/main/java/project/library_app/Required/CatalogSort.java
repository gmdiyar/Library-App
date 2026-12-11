package project.library_app.Required;

import project.library_app.App.Medias.LibraryItem;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/*
 * Big-O (n = number of items in the catalog)
 *
 * bubbleSort:          O(n^2) average and worst case: up to n-1 passes, each comparing up to n-1 neighbours.
 *                      O(n) best case: an already-sorted list stops after one pass with no swaps. O(1) extra space.
 * mergeSort:           O(n log n) in every case: the list is halved about log n times and every level merges all n items.
 *                      O(n) extra space for the merged lists.
 * binarySearchByTitle: O(log n): each comparison halves the range still to search. The list must already be sorted by title.
 *
 * For a catalog of 50,000 items I would use merge sort. Bubble sort would need on the order of 50,000^2 = 2.5 billion
 * comparisons, while merge sort needs about 50,000 * log2(50,000), roughly 780,000. Merge sort is also stable, so items
 * that tie (for example on checkout count) keep their previous order. Its O(n) extra memory is a small price at that size.
 */
public class CatalogSort {

    public static final Comparator<LibraryItem> BY_TITLE = Comparator.naturalOrder();

    public static final Comparator<LibraryItem> BY_CHECKOUT_COUNT =
            Comparator.comparingInt(LibraryItem::getUnitsLent).reversed().thenComparing(BY_TITLE);

    public static <T> void bubbleSort(List<T> list, Comparator<? super T> comparator) {
        for (int end = list.size() - 1; end > 0; end--) {
            boolean swapped = false;
            for (int i = 0; i < end; i++) {
                if (comparator.compare(list.get(i), list.get(i + 1)) > 0) {
                    T temp = list.get(i);
                    list.set(i, list.get(i + 1));
                    list.set(i + 1, temp);
                    swapped = true;
                }
            }
            if (!swapped) {
                return;
            }
        }
    }

    public static <T> List<T> mergeSort(List<T> list, Comparator<? super T> comparator) {
        if (list.size() <= 1) {
            return new ArrayList<>(list);
        }
        int mid = list.size() / 2;
        List<T> left = mergeSort(list.subList(0, mid), comparator);
        List<T> right = mergeSort(list.subList(mid, list.size()), comparator);
        return merge(left, right, comparator);
    }

    private static <T> List<T> merge(List<T> left, List<T> right, Comparator<? super T> comparator) {
        List<T> result = new ArrayList<>(left.size() + right.size());
        int i = 0;
        int j = 0;
        while (i < left.size() && j < right.size()) {
            if (comparator.compare(left.get(i), right.get(j)) <= 0) {
                result.add(left.get(i++));
            } else {
                result.add(right.get(j++));
            }
        }
        while (i < left.size()) {
            result.add(left.get(i++));
        }
        while (j < right.size()) {
            result.add(right.get(j++));
        }
        return result;
    }

    public static LibraryItem binarySearchByTitle(List<? extends LibraryItem> sortedByTitle, String title) {
        int low = 0;
        int high = sortedByTitle.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            LibraryItem item = sortedByTitle.get(mid);
            int comparison = title.compareTo(item.getTitle());
            if (comparison == 0) {
                return item;
            }
            if (comparison < 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return null;
    }

    public static void print(List<LibraryItem> catalog) {
        List<LibraryItem> byCount = new ArrayList<>(catalog);
        bubbleSort(byCount, BY_CHECKOUT_COUNT);
        System.out.println("Bubble sort by checkout count:");
        for (LibraryItem item : byCount) {
            System.out.println("  " + item.getUnitsLent() + "  " + item.getTitle());
        }

        List<LibraryItem> byTitle = mergeSort(catalog, BY_TITLE);
        System.out.println("Merge sort by title:");
        for (LibraryItem item : byTitle) {
            System.out.println("  " + item.getTitle());
        }
    }
}
