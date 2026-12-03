import java.awt.GridLayout;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

// main class that builds the window, handles clicks, and reads or writes the file
public class Main {
    // file path where the result line is saved
    private static final Path RESULT_FILE = Path.of("ticket_result.txt");

    // parent type variables holding child objects (polymorphism)
    private final Ticket regularTicket = new RegularTicket();
    private final Ticket premiumTicket = new PremiumTicket();

    // form controls
    private JFrame frame;
    private JTextField unitsField;
    private JLabel regularLabel;
    private JLabel premiumLabel;
    private JLabel statusLabel;

    // program starts here and opens the form safely on the swing thread
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().createAndShowForm());
    }

    // builds the window and connects the buttons
    private void createAndShowForm() {
        frame = new JFrame("School Event Ticket Cost");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(5, 2, 8, 8));

        // input label and text box
        JLabel inputLabel = new JLabel("Number of tickets:");
        unitsField = new JTextField(10);
        // tool tip to guide the user
        unitsField.setToolTipText("Enter a whole number from 1 to 100");

        // buttons for saving and reading
        JButton calcSaveButton = new JButton("Calculate and Save");
        JButton readButton = new JButton("Read Saved Result");

        // labels to show both ticket totals separately and status messages
        regularLabel = new JLabel(regularTicket.describe() + ": -");
        premiumLabel = new JLabel(premiumTicket.describe() + ": -");
        statusLabel = new JLabel("Enter 1 to 100 tickets.");

        // connect button clicks to their methods
        calcSaveButton.addActionListener(e -> handleCalculateAndSave());
        readButton.addActionListener(e -> handleReadSavedResult());

        // add parts to the window in order
        frame.add(inputLabel);
        frame.add(unitsField);
        frame.add(calcSaveButton);
        frame.add(readButton);
        frame.add(new JLabel("Regular total:"));
        frame.add(regularLabel);
        frame.add(new JLabel("Premium total:"));
        frame.add(premiumLabel);
        frame.add(new JLabel("Status / Saved:"));
        frame.add(statusLabel);

        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    // checks input, computes both totals, shows them, and saves one line to file
    private void handleCalculateAndSave() {
        String rawInput = unitsField.getText().trim();
        int units;

        // try converting text to a whole number
        try {
            units = Integer.parseInt(rawInput);
        } catch (NumberFormatException ex) {
            statusLabel.setText("Invalid input: please enter a whole number.");
            return;
        }

        // check if number is inside 1 to 100
        if (units < 1 || units > 100) {
            statusLabel.setText("Invalid range: enter 1 to 100 tickets.");
            return;
        }

        // call calculate through parent variables (polymorphism)
        int regularTotal = regularTicket.calculate(units);
        int premiumTotal = premiumTicket.calculate(units);

        // show both totals separately using overloaded describe(int)
        regularLabel.setText(regularTicket.describe(units));
        premiumLabel.setText(premiumTicket.describe(units));

        // build one readable line and write it to the file
        String line = "Tickets: " + units
                + " | " + regularTicket.getName() + ": PHP " + regularTotal
                + " | " + premiumTicket.getName() + ": PHP " + premiumTotal;

        try {
            Files.writeString(RESULT_FILE, line);
            statusLabel.setText("Saved to " + RESULT_FILE.getFileName());
        } catch (IOException ex) {
            statusLabel.setText("File error: could not save result.");
        }
    }

    // reads the saved line from file and shows it
    private void handleReadSavedResult() {
        try {
            if (!Files.exists(RESULT_FILE)) {
                statusLabel.setText("No saved file found yet.");
                return;
            }
            String saved = Files.readString(RESULT_FILE).trim();
            if (saved.isEmpty()) {
                statusLabel.setText("Saved file is empty.");
                return;
            }
            statusLabel.setText(saved);
        } catch (IOException ex) {
            statusLabel.setText("File error: could not read saved result.");
        }
    }
}
