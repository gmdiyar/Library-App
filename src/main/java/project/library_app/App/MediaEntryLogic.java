package project.library_app.App;

import project.library_app.App.Cache.AppCache;

public class MediaEntryLogic {

    public static void newBook(String title, Author author, String ISBN, int year) {
        System.out.println("New book entry -> Title: " + title + " Author: " + author.getName() + " ISBN: " + ISBN + " Year:" + year);
    }

    public static void newDVD(String title, int year) {
        System.out.println("New DVD entry: " + title + " " + year);
    }

    public static void newAudio(String title, int year) {
        System.out.println("New audio media entry: " + title + " " + year);
    }

    public static void newMisc(String title, String type, int year) {
        System.out.println("New misc media entry: " + title + " " + type + " " + year);
    }

    public static void newAuthor(String name, int birthYear) {
        Author author = new Author(name, birthYear);
        AppCache.getAuthors().add(author);
        System.out.println("New author entry: " + name + " " + birthYear);
    }
}
