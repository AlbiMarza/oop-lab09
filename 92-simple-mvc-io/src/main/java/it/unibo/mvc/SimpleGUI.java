package it.unibo.mvc;

import it.unibo.mvc.Controller;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

/**
 * A very simple program using a graphical interface.
 * 
 */
public final class SimpleGUI {

    private final JFrame myFrame = new JFrame("Java Swing GUI");

    private SimpleGUI(final Controller ctrl) {
        final JPanel canvas = new JPanel();
        canvas.setLayout(new BorderLayout());

        /* Adding TextArea */
        final JTextArea text = new JTextArea();
        canvas.add(text, BorderLayout.CENTER);

        /* Adding Save button */
        final JButton save = new JButton("Save");
        canvas.add(save, BorderLayout.SOUTH);

        myFrame.setContentPane(canvas);
        final Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        final int sw = (int) screen.getWidth();
        final int sh = (int) screen.getHeight();
        myFrame.setSize(sw / 2, sh / 2);
        myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    private void display() {
        myFrame.setVisible(true);
    }

    /**
     * Launches the application.
     */
    public static void main() {
        final SimpleGUI gui = new SimpleGUI(new Controller());
        gui.display();
    }
}
