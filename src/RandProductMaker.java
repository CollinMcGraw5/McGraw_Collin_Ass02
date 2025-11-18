import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class RandProductMaker extends JFrame {
    private JTextField nameField, descField, idField, costField, countField;
    private int recordCount = 0;
    private RandomAccessFile file;

    public RandProductMaker() {
        super("RandProductMaker");
        setLayout(new GridLayout(6, 2));

        nameField = new JTextField();
        descField = new JTextField();
        idField = new JTextField();
        costField = new JTextField();
        countField = new JTextField("0");
        countField.setEditable(false);

        add(new JLabel("Name:"));
        add(nameField);
        add(new JLabel("Description:"));
        add(descField);
        add(new JLabel("ID:"));
        add(idField);
        add(new JLabel("Cost:"));
        add(costField);
        add(new JLabel("Record Count:"));
        add(countField);

        JButton addButton = new JButton("Add");
        JButton quitButton = new JButton("Quit");

        add(addButton);
        add(quitButton);

        try {
            file = new RandomAccessFile("products.dat", "rw");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "File error: " + e.getMessage());
        }

        addButton.addActionListener(e -> addRecord());
        quitButton.addActionListener(e -> {
            try {
                file.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
            System.exit(0);
        });

        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void addRecord() {
        String name = nameField.getText().trim();
        String desc = descField.getText().trim();
        String id = idField.getText().trim();
        String costStr = costField.getText().trim();

        if (name.isEmpty() || desc.isEmpty() || id.isEmpty() || costStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        try {
            double cost = Double.parseDouble(costStr);
            Product p = new Product(name, desc, id, cost);
            file.seek(recordCount * Product.RECORD_SIZE);
            p.writeToFile(file);
            recordCount++;
            countField.setText(String.valueOf(recordCount));
            nameField.setText("");
            descField.setText("");
            idField.setText("");
            costField.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid cost.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Write error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new RandProductMaker();
    }
}