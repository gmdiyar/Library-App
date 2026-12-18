package project.library_app.Required;

import project.library_app.App.Medias.LibraryItem;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Bubble sort: O(n^2)
// Merge sort: O(n log n)
// Binary search: O(log n)
//
// The sorting algorithm I would use for a catalogue of size 50,000 would be
// merge sort. The reason for this is that bubble sort would be far too slow and
// merge sort is much more practical for arrays of this size. The reason for
// this is that bubble sort is O(n^2) time complexity, which is 50,000^2 = 2.5
// billion comparisons. Merge sort, on the other hand, is O(n log n) time which
// is around 800,000.
public class CatalogSort {

    public static final Comparator<LibraryItem> BY_TITLE =
            (a, b) -> a.getTitle().compareTo(b.getTitle());

    // Most checked out first
    public static final Comparator<LibraryItem> BY_CHECKOUT_COUNT =
            (a, b) -> Integer.compare(b.getUnitsLent(), a.getUnitsLent());

    // Swaps neighbors that are out of order, each pass moves the largest to the end
    public static <E> void bubbleSort(List<E> list, Comparator<? super E> comparator) {
        for (int i = 0; i < list.size() - 1; i++) {
            for (int j = 0; j < list.size() - 1 - i; j++) {
                if (comparator.compare(list.get(j), list.get(j + 1)) > 0) {
                    E temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
    }

    public static <E> void mergeSort(List<E> list, Comparator<? super E> comparator) {
        List<E> temp = new ArrayList<>(list);
        mergeSort(list, temp, 0, list.size() - 1, comparator);
    }

    // Splits the range in half, sorts both halves, then merges them
    private static <E> void mergeSort(List<E> list, List<E> temp, int left, int right, Comparator<? super E> comparator) {
        if (left >= right) {
            return;
        }
        int mid = left + (right - left) / 2;
        mergeSort(list, temp, left, mid, comparator);
        mergeSort(list, temp, mid + 1, right, comparator);
        mergeHelper(list, temp, left, mid, right, comparator);
    }

    // Copies the range to temp and merges the two sorted halves back into the list
    private static <E> void mergeHelper(List<E> list, List<E> temp, int left, int mid, int right, Comparator<? super E> comparator) {
        for (int i = left; i <= right; i++) {
            temp.set(i, list.get(i));
        }

        int i = left;
        int j = mid + 1;
        int k = left;

        while (i <= mid && j <= right) {
            if (comparator.compare(temp.get(i), temp.get(j)) <= 0) {
                list.set(k++, temp.get(i++));
            } else {
                list.set(k++, temp.get(j++));
            }
        }

        // Leftovers from the right half are already in place
        while (i <= mid) {
            list.set(k++, temp.get(i++));
        }
    }

    // Halves the search range each step, the list has to be sorted by title first
    public static LibraryItem binarySearch(List<LibraryItem> list, String title) {
        int low = 0;
        int high = list.size() - 1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            int comp = list.get(mid).getTitle().compareTo(title);
            if (comp == 0) {
                return list.get(mid);
            } else if (comp < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return null;
    }

    // Recursive prefix search base case: index== list.size(). We have reached
    // the end of the list so there is nothing left to search; the recursion
    // ends.
    // Recursive case:
    //
    // 1. Check item at the current index
    // 2. If the title starts with the prefix, add it to the list.
    // 3. Call prefixSearch() again with index + 1.
    //
    // This works because each recursion we increment the index in order to keep
    // moving towards the base case. And since the list is alphabetically
    // sorted, the found items are also sorted alphabetically.
    public static void prefixSearch(List<LibraryItem> list, String prefix, int index, List<LibraryItem> results) {
        if (index == list.size()) {
            return;
        }
        if (list.get(index).getTitle().startsWith(prefix)) {
            results.add(list.get(index));
        }
        prefixSearch(list, prefix, index + 1, results);
    }
}
