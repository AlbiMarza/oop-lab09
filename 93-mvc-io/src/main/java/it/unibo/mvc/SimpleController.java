package it.unibo.mvc;

import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/**
 * A simple implementation of the {@link Controller} interface.
 */
public final class SimpleController implements Controller {

    private final List<String> history = new LinkedList<>();
    private String nextString;

    @Override 
    public void setNextString(final String nexString) {
        this.nextString = Objects.requireNonNull(nexString, "This method does not accept null values");
    }

    @Override 
    public String getNextString() {
        return this.nextString;
    }

    @Override 
    public List<String> getStringList() {
        return this.history;
    }

    @Override 
    public void printCurrentString() {
        if (this.nextString == null) {
            throw new IllegalStateException("No string available");
        } else {
            history.add(this.nextString);
            IO.println(this.nextString);
        }
    }
}
