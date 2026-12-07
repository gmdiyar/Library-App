package project.library_app.App.Checkout;

import project.library_app.App.Cache.AppCache;
import project.library_app.Util.IdGenerator;

public class RegisterPatron {

    public static void register(String first, String last, int age) {
        IdGenerator idgen = new IdGenerator();
        int id = idgen.getRandomID();
        Patron patron = new Patron(first, last, age, id);

        AppCache.getPatrons().add(patron);
    }

}
