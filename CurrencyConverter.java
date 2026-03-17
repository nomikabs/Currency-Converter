import java.awt.*;
import java.io.*;
import java.net.*;
import javax.swing.*;

public class CurrencyConverter extends JFrame {

    JTextField amountField;
    JComboBox<String> fromCurrency;
    JComboBox<String> toCurrency;
    JLabel resultLabel;

    String[] currencies = {
            "USD","EUR","GBP","INR","JPY","AUD","CAD","CHF","CNY","SGD",
            "HKD","NZD","KRW","SEK","NOK","DKK","RUB","BRL","ZAR","MXN",
            "AED","SAR","THB","MYR","IDR","TRY","PLN","HUF","CZK","ILS",
            "PHP","PKR","BDT","LKR","VND","EGP","NGN","KES","GHS","MAD",
            "TND","ARS","CLP","COP","PEN","UYU","BOB","QAR","KWD","BHD"
    };

    public CurrencyConverter() {

        setTitle("Currency Converter");
        setSize(420,380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(25,25,70));

        JLabel title = new JLabel("Currency Converter");
        title.setBounds(90,20,250,30);
        title.setFont(new Font("Arial",Font.BOLD,22));
        title.setForeground(Color.WHITE);
        panel.add(title);

        JLabel amountLabel = new JLabel("Enter Amount:");
        amountLabel.setBounds(40,80,120,25);
        amountLabel.setForeground(Color.WHITE);
        panel.add(amountLabel);

        amountField = new JTextField();
        amountField.setBounds(170,80,160,25);
        panel.add(amountField);

        JLabel fromLabel = new JLabel("From Currency:");
        fromLabel.setBounds(40,120,120,25);
        fromLabel.setForeground(Color.WHITE);
        panel.add(fromLabel);

        fromCurrency = new JComboBox<>(currencies);
        fromCurrency.setBounds(170,120,160,25);
        panel.add(fromCurrency);

        JLabel toLabel = new JLabel("To Currency:");
        toLabel.setBounds(40,160,120,25);
        toLabel.setForeground(Color.WHITE);
        panel.add(toLabel);

        toCurrency = new JComboBox<>(currencies);
        toCurrency.setBounds(170,160,160,25);
        panel.add(toCurrency);

        JButton swapButton = new JButton("↔ Swap");
        swapButton.setBounds(140,195,120,30);
        swapButton.setBackground(Color.ORANGE);
        panel.add(swapButton);

        JButton convertButton = new JButton("Convert");
        convertButton.setBounds(140,230,120,35);
        convertButton.setBackground(Color.GREEN);
        convertButton.setFocusPainted(false);
        panel.add(convertButton);

        resultLabel = new JLabel("Result:");
        resultLabel.setBounds(60,290,300,30);
        resultLabel.setFont(new Font("Arial",Font.BOLD,16));
        resultLabel.setForeground(Color.YELLOW);
        panel.add(resultLabel);

        convertButton.addActionListener(e -> convertCurrency());

        swapButton.addActionListener(e -> {
            Object temp = fromCurrency.getSelectedItem();
            fromCurrency.setSelectedItem(toCurrency.getSelectedItem());
            toCurrency.setSelectedItem(temp);
        });

        add(panel);
        setVisible(true);
    }

    public void convertCurrency() {

        try {

            double amount = Double.parseDouble(amountField.getText());

            String from = fromCurrency.getSelectedItem().toString();
            String to = toCurrency.getSelectedItem().toString();

            double rate = getExchangeRate(from,to);

            double result = amount * rate;

            String symbol = getSymbol(to);

            resultLabel.setText("Result: " + symbol + " " + String.format("%.2f", result) + " " + to);

        }
        catch(Exception e){

            JOptionPane.showMessageDialog(this,"Invalid input or API error");

        }
    }

    public double getExchangeRate(String from, String to) {

        try {

            String urlStr = "https://open.er-api.com/v6/latest/" + from;

            URL url = new URL(urlStr);

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()));

            String line;
            StringBuilder response = new StringBuilder();

            while((line = reader.readLine()) != null) {

                response.append(line);

            }

            reader.close();

            String json = response.toString();

            String search = "\"" + to + "\":";

            int index = json.indexOf(search) + search.length();

            int end = json.indexOf(",", index);

            String rate = json.substring(index,end);

            return Double.parseDouble(rate);

        }
        catch(Exception e){

            e.printStackTrace();

        }

        return 0;
    }

    public String getSymbol(String currency){

        switch(currency){

            case "USD": return "$";
            case "EUR": return "€";
            case "GBP": return "£";
            case "INR": return "₹";
            case "JPY": return "¥";
            case "KRW": return "₩";
            case "RUB": return "₽";
            case "TRY": return "₺";
            case "THB": return "฿";
            case "PLN": return "zł";
            case "CNY": return "¥";
            case "BRL": return "R$";
            case "SAR": return "﷼";
            case "AED": return "د.إ";
            default: return currency;
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new CurrencyConverter());

    }
}