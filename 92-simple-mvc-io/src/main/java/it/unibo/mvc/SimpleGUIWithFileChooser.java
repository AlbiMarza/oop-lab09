package it.unibo.mvc;

import it.unibo.mvc.Controller;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.LayoutManager;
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
public final class SimpleGUIWithFileChooser {

    private final JFrame myFrame = new JFrame("Java Swing GUI");

    private SimpleGUIWithFileChooser(final Controller ctrl) {
        final JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());

        /* Adding TextArea */
        final JTextArea text = new JTextArea();
        mainPanel.add(text, BorderLayout.CENTER);

        /* Adding Save button */
        final JButton save = new JButton("Save");
        save.addActionListener(new ActionListener() {
            @Override 
            public void actionPerformed(final ActionEvent event) {
                try {
                    ctrl.save(text.getText());
                } catch(final IOException e) {
                    JOptionPane.showMessageDialog(null, e.getMessage(), "An error occurred", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        mainPanel.add(save, BorderLayout.SOUTH);

        /* Adding Browse Feature */
        final JPanel browsePanel = new JPanel();
        browsePanel.setLayout(new BorderLayout());

        final JTextField filePath = new JTextField(ctrl.getCurrentFilePath());
        filePath.setEditable(false);
        browsePanel.add(filePath, BorderLayout.CENTER);

        final JButton browse = new JButton("Browse...");
        browse.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(final ActionEvent event) {
                final JFileChooser fc = new JFileChooser("Choose where to save");
                fc.setSelectedFile(ctrl.getCurrentFile());
                final int result = fc.showSaveDialog(myFrame);
                switch (result) {
                    case JFileChooser.APPROVE_OPTION:
                        final File newDest = fc.getSelectedFile();
                        ctrl.setCurrentFile(newDest);
                        filePath.setText(newDest.getPath());
                        break;
                    case JFileChooser.CANCEL_OPTION:
                        break;
                    default:
                        JOptionPane.showMessageDialog(myFrame, result, "fah", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        browsePanel.add(browse, BorderLayout.LINE_END);

        mainPanel.add(browsePanel, BorderLayout.NORTH);
        
        /* Frame Config */
        myFrame.setContentPane(mainPanel);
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
        final SimpleGUIWithFileChooser gui = new SimpleGUIWithFileChooser(new Controller());
        gui.display();
    }
}
