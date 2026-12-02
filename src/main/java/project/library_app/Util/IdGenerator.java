package project.library_app.Util;

import java.util.HashSet;
import java.util.Random;

public class IdGenerator {

    HashSet<Integer> usedIDs = new HashSet<>();
    Random rand = new Random();

    public int getRandomID() {
        int ID;
        do {
            ID = rand.nextInt(999999);
        } while (usedIDs.contains(ID));

        usedIDs.add(ID);
        return ID;
    }
}
