import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class InvoiceFrame extends JFrame {
    private JTextField titleField;
    private JTextField nameField;
    private JTextField addressField;

    private JTextField productNameField;
    private JTextField unitPriceField;
    private JTextField quantityField;

    private JTextArea displayArea;
    private Invoice invoice;

    private JPanel topPanel;
    private JPanel middlePanel;
    private JPanel buttonPanel;


    public InvoiceFrame() {
        setTitle("Invoice Generator");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setVisible(true);

        // Top panel for invoice and customer info
        JPanel topPanel = new JPanel(new GridLayout(3, 2));
        titleField = new JTextField();
        nameField = new JTextField();
        addressField = new JTextField();
        topPanel.add(new JLabel("Invoice Title:"));
        topPanel.add(titleField);
        topPanel.add(new JLabel("Customer Name:"));
        topPanel.add(nameField);
        topPanel.add(new JLabel("Customer Address:"));
        topPanel.add(addressField);

        // Middle panel for product info
        JPanel middlePanel = new JPanel(new GridLayout(3, 2));
        productNameField = new JTextField();
        unitPriceField = new JTextField();
        quantityField = new JTextField();
        middlePanel.add(new JLabel("Product Name:"));
        middlePanel.add(productNameField);
        middlePanel.add(new JLabel("Unit Price:"));
        middlePanel.add(unitPriceField);
        middlePanel.add(new JLabel("Quantity:"));
        middlePanel.add(quantityField);

        // Buttons
        JButton createInvoiceButton = new JButton("Create Invoice");
        JButton addItemButton = new JButton("Add Line Item");
        JPanel buttonPanel = new JPanel();
        buttonPanel.add(createInvoiceButton);
        buttonPanel.add(addItemButton);

        // Area that displays invoice
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(displayArea);

        // Layout
        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.add(topPanel, BorderLayout.NORTH);
        inputPanel.add(middlePanel, BorderLayout.CENTER);
        inputPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        // Button actions
        createInvoiceButton.addActionListener(e -> {
            String title = titleField.getText();
            String name = nameField.getText();
            String address = addressField.getText();
            Customer customer = new Customer(name, address);
            invoice = new Invoice(title, customer);
            displayArea.setText("Invoice created.\n");
        });

        addItemButton.addActionListener(e -> {
            if (invoice == null) {
                displayArea.setText("Please create an invoice first.\n");
                return;
            }

            try {
                String productName = productNameField.getText();
                double unitPrice = Double.parseDouble(unitPriceField.getText());
                int quantity = Integer.parseInt(quantityField.getText());

                Product product = new Product(productName, unitPrice);
                LineItem item = new LineItem(product, quantity);
                invoice.addLineItem(item);

                displayArea.setText(invoice.toString());
            } catch (NumberFormatException ex) {
                displayArea.setText("Please enter valid numbers for unit price and quantity.\n");
            }
        });
    }

    }
