import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;
import java.util.stream.Collectors;
import java.util.List;

public class DataStreamsFrame extends JFrame {
    private JTextArea originalArea, filteredArea;
    private JTextField searchField;
    private JButton loadBtn, searchBtn, quitBtn;
    private File loadedFile;

    public DataStreamsFrame() {
        setTitle("Lab 09 - Java Data Streams");
        setSize(1000, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel topPnl = new JPanel();
        topPnl.add(new JLabel("Search String: "));
        searchField = new JTextField(25);
        topPnl.add(searchField);
        add(topPnl, BorderLayout.NORTH);

        JPanel displayPnl = new JPanel(new GridLayout(1, 2));
        originalArea = new JTextArea();
        filteredArea = new JTextArea();
        originalArea.setEditable(false);
        filteredArea.setEditable(false);

        displayPnl.add(new JScrollPane(originalArea));
        displayPnl.add(new JScrollPane(filteredArea));
        add(displayPnl, BorderLayout.CENTER);

        JPanel controlPnl = new JPanel();
        loadBtn = new JButton("Load File");
        searchBtn = new JButton("Search File");
        quitBtn = new JButton("Quit");

        loadBtn.addActionListener(e -> loadFile());
        searchBtn.addActionListener(e -> performSearch());
        quitBtn.addActionListener(e -> System.exit(0));

        controlPnl.add(loadBtn);
        controlPnl.add(searchBtn);
        controlPnl.add(quitBtn);
        add(controlPnl, BorderLayout.SOUTH);
    }

    private void loadFile() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            loadedFile = chooser.getSelectedFile();
            originalArea.setText("");
            try (Stream<String> lines = Files.lines(Paths.get(loadedFile.getPath()))) {
                lines.forEach(line -> originalArea.append(line + "\n"));
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }
    }

    private void performSearch() {
        if (loadedFile == null) {
            JOptionPane.showMessageDialog(this, "Please load a file first!");
            return;
        }
        String target = searchField.getText().toLowerCase();
        filteredArea.setText("");

        try (Stream<String> lines = Files.lines(Paths.get(loadedFile.getPath()))) {
            List<String> matches = lines
                    .filter(line -> line.toLowerCase().contains(target))
                    .collect(Collectors.toList());

            matches.forEach(line -> filteredArea.append(line + "\n"));
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Search Error: " + ex.getMessage());
        }
    }
}