package it.unibo.mvc;

import java.util.List;

/**
 * This interface represents a controller in the MVC pattern,
 * responsible for managing the flow of data between the model and the view.
 */
public interface Controller {

    /**
     * Sets the next String to print.
     * 
     * @param nextString next string to print
     */
    void setNextString(final String nextString);

    /**
     * Returns the next string to print.
     * 
     * @return next string to print
     */
    String getNextString();

    /**
     * Returns a list of all printed strings.
     * 
     * @return  history of all printed strings
     */
    List<String> getStringList();

    /**
     * Prints the current string.
     */
    void printCurrentString();

}
