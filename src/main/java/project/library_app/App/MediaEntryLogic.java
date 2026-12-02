package project.library_app.App;

import project.library_app.App.Cache.AppCache;
import project.library_app.App.Medias.*;
import project.library_app.Util.IdGenerator;

public class MediaEntryLogic {

    static IdGenerator id = new IdGenerator();

    public static void newBook(String title, Author author, int year) {
        Book book = new Book(title, author, id.getRandomID(), year);
        AppCache.getBooks().add(book);
        System.out.println("New book entry -> Title: " + title + " Author: " + author.getName() + " ISBN: " + " Year: " + year);
    }

    public static void newDVD(String title, int year, int runTime) {
        DVD dvd = new DVD(title, id.getRandomID(), year, runTime);
        AppCache.getDVDs().add(dvd);
        System.out.println("New DVD entry: " + title + " " + year);
    }

    public static void newAudio(String title, int year, String narrator) {
        AudioBook audiobook = new AudioBook(title, id.getRandomID(), year, narrator);
        AppCache.getAudiobooks().add(audiobook);
        System.out.println("New audio media entry: " + title + " " + year);
    }

    public static void newMisc(String title, String type, int year) {



        MiscItem miscItem = new MiscItem(title, id.getRandomID(), year, type);
        AppCache.getMiscitems().add(miscItem);
        System.out.println("New misc media entry: " + title + " " + type + " " + year);
    }

    public static void newAuthor(String name, int birthYear) {
        Author author = new Author(name, birthYear);
        AppCache.getAuthors().add(author);
        System.out.println("New author entry: " + name + " " + birthYear);
    }
}
