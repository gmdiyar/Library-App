package project.library_app.App.Medias;

import java.util.Objects;

public class Author {
    private final String name;
    private final int birthYear;

    public Author(String name, int birthYear) {
        this.name = name;
        this.birthYear = birthYear;
    }

    public String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    @Override
    public String toString() {
        return "name: " + name + ". birth year: " + birthYear;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Author)) {
            return false;
        }
        Author a = (Author) o;
        return Objects.equals(name, a.name) && birthYear == a.birthYear;
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, birthYear);
    }
}
