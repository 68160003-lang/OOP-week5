package week5;
import javax.swing.*;
import java.awt.*;
import java.io.*;

public class lab5_8 {

    static File currentFile = null;

    public static void main(String[] args) {

        // ===== Frame =====
        JFrame frame = new JFrame("ชื่อนามสกุล รหัสนิสิต เลขที่ nxx");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== TextArea =====
        JTextArea textArea = new JTextArea();
        JScrollPane scrollPane = new JScrollPane(textArea);
        frame.add(scrollPane, BorderLayout.CENTER);

        // ===== Menu Bar =====
        JMenuBar menuBar = new JMenuBar();
        JMenu menuFile = new JMenu("File");

        JMenuItem itemNew = new JMenuItem("New");
        JMenuItem itemOpen = new JMenuItem("Open");
        JMenuItem itemSave = new JMenuItem("Save");
        JMenuItem itemSaveAs = new JMenuItem("Save As");
        JMenuItem itemExit = new JMenuItem("Exit");

        menuFile.add(itemNew);
        menuFile.add(itemOpen);
        menuFile.addSeparator();
        menuFile.add(itemSave);
        menuFile.add(itemSaveAs);
        menuFile.addSeparator();
        menuFile.add(itemExit);

        menuBar.add(menuFile);
        frame.setJMenuBar(menuBar);

        // ===== New =====
        itemNew.addActionListener(e -> {
            textArea.setText("");
            currentFile = null;
        });

        // ===== Open =====
        itemOpen.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showOpenDialog(frame) == JFileChooser.APPROVE_OPTION) {
                currentFile = chooser.getSelectedFile();
                try (BufferedReader br = new BufferedReader(new FileReader(currentFile))) {
                    textArea.setText("");
                    String line;
                    while ((line = br.readLine()) != null) {
                        textArea.append(line + "\n");
                    }
                } catch (IOException ex) {
                    JOptionPane.showMessageDialog(frame, "Cannot open file");
                }
            }
        });

        // ===== Save =====
        itemSave.addActionListener(e -> {
            if (currentFile == null) {
                itemSaveAs.doClick();
            } else {
                saveFile(frame, textArea, currentFile);
            }
        });

        // ===== Save As =====
        itemSaveAs.addActionListener(e -> {
            JFileChooser chooser = new JFileChooser();
            if (chooser.showSaveDialog(frame) == JFileChooser.APPROVE_OPTION) {
                currentFile = chooser.getSelectedFile();
                saveFile(frame, textArea, currentFile);
            }
        });

        // ===== Exit =====
        itemExit.addActionListener(e -> System.exit(0));

        frame.setVisible(true);
    }

    // ===== Method Save File =====
    private static void saveFile(JFrame frame, JTextArea textArea, File file) {
        try (PrintWriter pw = new PrintWriter(file)) {
            pw.write(textArea.getText());
            JOptionPane.showMessageDialog(frame, "Save file successfully");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Cannot save file");
        }
    }
}
