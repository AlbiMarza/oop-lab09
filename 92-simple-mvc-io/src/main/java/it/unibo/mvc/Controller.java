package it.unibo.mvc;

import java.io.File;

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
    public void setCurrentFile(final String path) {
        this.current = new File(path);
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
     * Returns current file's path:
     * 
     * @return current file's path
     */
    public String getCurrentFilePath() {
        return current.getPath();
    }

     

}
