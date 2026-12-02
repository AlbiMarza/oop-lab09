package it.unibo.mvc;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * Application controller. Performs the I/O.
 */
public class Controller {

    private static final String HOME = System.getProperty("user.home");
    private static final String DEFAULT_FILE = "default_output.txt";

    private File current = new File(HOME + File.separator + DEFAULT_FILE);

    /**
     * Sets the current file
     */
    public void setCurrentFile(final File file) {
        final File parent = file.getParentFile();
        if (parent.exists()) {
            current = file;
        } else {
            throw new IllegalArgumentException("Cannot save into a non-existing file.");
        }
    }
    /**
     * Returns the current file.
     * 
     * @return the current file
     */
    public File getCurrentFile() {
        return current;
    }

    /**
     * Saves text in the designed file.
     * 
     * @param text to save
     * 
     * @throws IOException if the writing fails
     */
    public void save(final String text) throws IOException {
        try (PrintStream out = new PrintStream(current, StandardCharsets.UTF_8)) {
            out.println(text);
        }
    }

    /**
     * Returns current file's path:
     * 
     * @return current file's path
     */
    public String getCurrentFilePath() {
        return current.getPath();
    }

     

}
