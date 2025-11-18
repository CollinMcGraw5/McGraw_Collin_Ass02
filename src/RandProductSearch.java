import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class RandProductSearch extends JFrame {
    private JTextField searchField;
    private JTextArea resultArea;

    public RandProductSearch() {
        super("RandProductSearch");
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout());
        searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");
        JButton quitButton = new JButton("Quit");

        topPanel.add(new JLabel("Search Name:"));
        topPanel.add(searchField);
        topPanel.add(searchButton);
        topPanel.add(quitButton);

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(resultArea);

        add(topPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        searchButton.addActionListener(e -> searchProducts());
        quitButton.addActionListener(e -> System.exit(0));

        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void searchProducts() {
        String query = searchField.getText().trim().toLowerCase();
        resultArea.setText("");

        try (RandomAccessFile file = new RandomAccessFile("products.dat", "r")) {
            long numRecords = file.length() / Product.RECORD_SIZE;
            for (int i = 0; i < numRecords; i++) {
                file.seek(i * Product.RECORD_SIZE);
                Product p = Product.readFromFile(file);
                if (p.toString().toLowerCase().contains(query)) {
                    resultArea.append(p.toString() + "\n");
                }
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Read error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new RandProductSearch();
    }
}