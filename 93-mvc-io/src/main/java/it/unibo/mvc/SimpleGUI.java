package it.unibo.mvc;

import it.unibo.mvc.SimpleController;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import java.util.List;

/**
 * A very simple program using a graphical interface.
 *
 */
public final class SimpleGUI {

    private final JFrame myFrame = new JFrame();
    private final Controller ctrl;

    private SimpleGUI(final Controller ctrl) {

        this.ctrl = ctrl;
        
        /* Creating main panel */
        final JPanel canvas = new JPanel();
        canvas.setLayout(new BorderLayout());

        /* Adding the components */
        final JTextField textField = new JTextField();
        final JTextArea textArea = new JTextArea();
        textArea.setEditable(false);
        final JButton print = new JButton("Print");
        final JButton show = new JButton("Show history");

        /* Assembling the GUI */
        canvas.add(textField, BorderLayout.NORTH);
        canvas.add(textArea, BorderLayout.CENTER);

        final JPanel lowerJPanel = new JPanel(new GridLayout(1, 2));
        canvas.add(lowerJPanel, BorderLayout.SOUTH);

        lowerJPanel.add(show);
        lowerJPanel.add(print);

        /* Setting up the GUI */
        myFrame.setContentPane(canvas);
        final Dimension screen = Toolkit.getDefaultToolkit().getScreenSize();
        final int sw = (int) screen.getWidth();
        final int sh = (int) screen.getHeight();
        myFrame.setSize(sw / 2, sh / 2);
        myFrame.setLocationByPlatform(true);
        myFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        print.addActionListener(new ActionListener() {
            @Override 
            public void actionPerformed(final ActionEvent e) {
                SimpleGUI.this.ctrl.setNextString(textField.getText());
                SimpleGUI.this.ctrl.printCurrentString();
            }
        });

        show.addActionListener(new ActionListener() {
            @Override 
            public void actionPerformed(final ActionEvent e) {
                final StringBuilder text = new StringBuilder();
                final List<String> history = SimpleGUI.this.ctrl.getStringList();
                for (final String string : history) {
                    text.append(string).append('\n');
                }
                textArea.setText(text.toString());
            }
        });
    }

    private void display() {
        myFrame.setVisible(true);
    }

    /**
     * Launches the application.
     */
    public static void main() {
        final SimpleGUI gui = new SimpleGUI(new SimpleController());
        gui.display();
    }

}
