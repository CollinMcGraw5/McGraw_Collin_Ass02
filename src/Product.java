import java.io.*;

public class Product {
    public static final int NAME_LENGTH = 35;
    public static final int DESC_LENGTH = 75;
    public static final int ID_LENGTH = 6;
    public static final int RECORD_SIZE = (NAME_LENGTH + DESC_LENGTH + ID_LENGTH) * 2 + 8; // 2 bytes per char + 8 for double

    private String name;
    private String description;
    private String ID;
    private double cost;

    public Product(String name, String description, String ID, double cost) {
        this.name = pad(name, NAME_LENGTH);
        this.description = pad(description, DESC_LENGTH);
        this.ID = pad(ID, ID_LENGTH);
        this.cost = cost;
    }

    private String pad(String s, int length) {
        return String.format("%-" + length + "s", s);
    }

    public void writeToFile(RandomAccessFile file) throws IOException {
        file.writeChars(name);
        file.writeChars(description);
        file.writeChars(ID);
        file.writeDouble(cost);
    }

    public static Product readFromFile(RandomAccessFile file) throws IOException {
        String name = readFixedString(file, NAME_LENGTH);
        String desc = readFixedString(file, DESC_LENGTH);
        String id = readFixedString(file, ID_LENGTH);
        double cost = file.readDouble();
        return new Product(name.trim(), desc.trim(), id.trim(), cost);
    }

    private static String readFixedString(RandomAccessFile file, int length) throws IOException {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(file.readChar());
        }
        return sb.toString();
    }

    @Override
    public String toString() {
        return String.format("Name: %s\nDescription: %s\nID: %s\nCost: %.2f\n", name.trim(), description.trim(), ID.trim(), cost);
    }
}