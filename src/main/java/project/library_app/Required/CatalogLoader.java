package project.library_app.Required;

import project.library_app.App.Cache.AppCache;
import project.library_app.App.Medias.*;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class CatalogLoader {

    // Loads the catalog from the CSV, the finally block always prints the count
    public static void load(String fileName) {
        int itemsLoaded = 0;

        try (BufferedReader input = new BufferedReader(new FileReader(fileName))) {
            // Skips the header line
            input.readLine();
            String line;
            while ((line = input.readLine()) != null) {
                addItem(line.split(","));
                itemsLoaded++;
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error, catalog file not found: " + e);
        } catch (IOException e) {
            System.out.println("Error, I/O exception: " + e);
        // Any bad line stops the load here
        } catch (Exception e) {
            System.out.println("Error, bad line in catalog file: " + e);
        } finally {
            System.out.println("Items loaded: " + itemsLoaded);
        }
    }

    // The first column decides which item type gets built
    private static void addItem(String[] parts) {
        String title = parts[1];
        String id = parts[2];
        int year = Integer.parseInt(parts[3]);

        switch (parts[0]) {
            case "Book" -> {
                Author author = new Author(parts[4], Integer.parseInt(parts[5]));
                Book book = new Book(title, author, id, year);
                AppCache.addToCatalog(book);
                AppCache.getBooks().add(book);
                if (!AppCache.getAuthors().contains(author)) {
                    AppCache.getAuthors().add(author);
                }
            }
            case "DVD" -> {
                DVD dvd = new DVD(title, id, year, Integer.parseInt(parts[4]));
                AppCache.addToCatalog(dvd);
                AppCache.getDVDs().add(dvd);
            }
            case "AudioBook" -> {
                AudioBook audiobook = new AudioBook(title, id, year, parts[4]);
                AppCache.addToCatalog(audiobook);
                AppCache.getAudiobooks().add(audiobook);
            }
            case "Misc" -> {
                MiscItem miscItem = new MiscItem(title, id, year, parts[4]);
                AppCache.addToCatalog(miscItem);
                AppCache.getMiscitems().add(miscItem);
            }
        }
    }
}
