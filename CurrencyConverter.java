package currencyconverter;

import javax.swing.*;
import java.awt.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;

public class CurrencyConverter extends JFrame {
    private final JComboBox<String> fromCurrency;
    private final JComboBox<String> toCurrency;
    private final JTextField amountField;
    private final JLabel resultLabel;
    private final HashMap<String, BigDecimal> exchangeRates;

    public CurrencyConverter() {
        setTitle("Currency Exchange Converter");
        setSize(420, 280);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Use an empty border to give the components some breathing room
        JPanel mainPanel = new JPanel(new GridLayout(5, 2, 10, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Exchange rates relative to PKR (Base: 1 PKR)
        exchangeRates = new HashMap<>();
        exchangeRates.put("PKR", new BigDecimal("1.0"));
        exchangeRates.put("USD", new BigDecimal("280.0"));
        exchangeRates.put("GBP", new BigDecimal("380.0"));
        exchangeRates.put("EUR", new BigDecimal("325.0"));
        exchangeRates.put("AED", new BigDecimal("76.0"));
        exchangeRates.put("INR", new BigDecimal("3.4"));
        exchangeRates.put("CNY", new BigDecimal("39.0"));
        exchangeRates.put("AUD", new BigDecimal("185.0"));
        exchangeRates.put("CAD", new BigDecimal("200.0"));
        exchangeRates.put("TRY", new BigDecimal("8.5"));
        exchangeRates.put("JPY", new BigDecimal("1.8"));

        String[] currencies = exchangeRates.keySet().toArray(new String[0]);

        fromCurrency = new JComboBox<>(currencies);
        toCurrency = new JComboBox<>(currencies);
        amountField = new JTextField();
        resultLabel = new JLabel("Converted Amount: 0.00", SwingConstants.CENTER);
        resultLabel.setFont(new Font("Arial", Font.BOLD, 13));

        JButton convertButton = new JButton("Convert");
        convertButton.setBackground(new Color(70, 130, 180)); // Nice steel blue color
        convertButton.setForeground(Color.WHITE);
        convertButton.setFocusPainted(false);

        mainPanel.add(new JLabel("From Currency:"));
        mainPanel.add(fromCurrency);
        mainPanel.add(new JLabel("To Currency:"));
        mainPanel.add(toCurrency);
        mainPanel.add(new JLabel("Enter Amount:"));
        mainPanel.add(amountField);
        mainPanel.add(new JComponent() {}); // Empty placeholder to align button nicely
        mainPanel.add(convertButton);
        
        // Spanning the result across both columns visually
        setLayout(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);
        add(resultLabel, BorderLayout.SOUTH);

        convertButton.addActionListener(e -> convertCurrency());

        setVisible(true);
    }

    private void convertCurrency() {
        try {
            String from = fromCurrency.getSelectedItem().toString();
            String to = toCurrency.getSelectedItem().toString();
            String inputText = amountField.getText().trim();

            if (inputText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter an amount.", "Input Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            BigDecimal amount = new BigDecimal(inputText);

            if (amount.compareTo(BigDecimal.ZERO) < 0) {
                JOptionPane.showMessageDialog(this, "Amount cannot be negative.", "Value Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Conversion Math using BigDecimal to prevent floating point issues
            BigDecimal fromRate = exchangeRates.get(from);
            BigDecimal toRate = exchangeRates.get(to);

            BigDecimal inPKR = amount.multiply(fromRate);
            BigDecimal converted = inPKR.divide(toRate, 2, RoundingMode.HALF_UP);

            resultLabel.setText(String.format("Converted Amount: %s %s", converted.toPlainString(), to));
            
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric amount.", "Format Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        // Ensuring UI is built on the Event Dispatch Thread
        SwingUtilities.invokeLater(CurrencyConverter::new);
    }
}