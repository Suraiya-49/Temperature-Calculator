import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class TempCal extends JFrame {

    private JPanel contentPane;
    private JComboBox<String> comboBox1;
    private JComboBox<String> comboBox2;
    private JTextField resultField;
    private JTextField textField;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                TempCal frame = new TempCal();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public TempCal() {
        setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\Iconic Galaxy\\Downloads\\Tamcalicon.jpeg"));
        setTitle("Temperature Calculator");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(600, 150, 406, 591);
        contentPane = new JPanel();
        contentPane.setBackground(new Color(112, 128, 144));
        contentPane.setForeground(new Color(112, 128, 144));
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        resultField = new JTextField();
        resultField.setFont(new Font("Tahoma", Font.BOLD, 24));
        resultField.setColumns(10);
        resultField.setBounds(12, 201, 365, 71);
        resultField.setEditable(false);
        contentPane.add(resultField);

        textField = new JTextField();
        textField.setFont(new Font("Tahoma", Font.BOLD, 24));
        textField.setColumns(10);
        textField.setBounds(12, 65, 365, 71);
        contentPane.add(textField);

        comboBox1 = new JComboBox<>();
        comboBox1.setFont(new Font("Tahoma", Font.BOLD, 16));
        comboBox1.setBounds(163, 13, 214, 39);
        contentPane.add(comboBox1);

        comboBox2 = new JComboBox<>();
        comboBox2.setFont(new Font("Tahoma", Font.BOLD, 16));
        comboBox2.setBounds(163, 149, 214, 39);
        contentPane.add(comboBox2);

        String[] units = { "Celcius", "Fahrenheit", "Kelvin", "Reaumur", "Rankine" };
        for (String unit : units) {
            comboBox1.addItem(unit);
            comboBox2.addItem(unit);
        }

        JLabel lblFrom = new JLabel("From:");
        lblFrom.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblFrom.setForeground(Color.WHITE);
        lblFrom.setBounds(12, 23, 166, 16);
        contentPane.add(lblFrom);

        JLabel lblTo = new JLabel("To:");
        lblTo.setForeground(Color.WHITE);
        lblTo.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblTo.setBounds(12, 159, 166, 16);
        contentPane.add(lblTo);

        String[] buttons = { "7", "8", "9", "4", "5", "6", "1", "2", "3", ".", "0" };
        int x = 12, y = 337;
        for (int i = 0; i < buttons.length; i++) {
            String label = buttons[i];
            JButton btn = new JButton(label);
            btn.setFont(new Font("Tahoma", Font.BOLD, 18));
            btn.setBounds(x, y, 97, 39);
            contentPane.add(btn);
            btn.addActionListener(e -> textField.setText(textField.getText() + label));

            x += 133;
            if ((i + 1) % 3 == 0) {
                x = 12;
                y += 52;
            }
        }

        JButton btnDel = new JButton("Del");
        btnDel.setBackground(new Color(153, 51, 51));
        btnDel.setForeground(Color.WHITE);
        btnDel.setFont(new Font("Tahoma", Font.BOLD, 18));
        btnDel.setBounds(280, 285, 97, 39);
        btnDel.addActionListener(e -> {
            if (textField.getText().length() > 0) {
                textField.setText(textField.getText().substring(0, textField.getText().length() - 1));
            }
        });
        contentPane.add(btnDel);

        JButton button_ac = new JButton("AC");
        button_ac.setForeground(Color.WHITE);
        button_ac.setBackground(new Color(0, 51, 51));
        button_ac.setFont(new Font("Tahoma", Font.BOLD, 18));
        button_ac.setBounds(145, 285, 97, 39);
        button_ac.addActionListener(e -> {
            textField.setText(null);
            resultField.setText(null);
        });
        contentPane.add(button_ac);

        JButton button_equal = new JButton("=");
        button_equal.setForeground(Color.WHITE);
        button_equal.setBackground(Color.BLACK);
        button_equal.setFont(new Font("Tahoma", Font.BOLD, 18));
        button_equal.setBounds(280, 493, 97, 39);
        button_equal.addActionListener(e -> {
            try {
                double number = Double.parseDouble(textField.getText());
                String input = (String) comboBox1.getSelectedItem();
                String output = (String) comboBox2.getSelectedItem();
                double finalResult = convertTemperature(number, input, output);
                resultField.setText(String.format("%.2f", finalResult));
            } catch (NumberFormatException ex) {
                resultField.setText("Invalid input");
            }
        });
        contentPane.add(button_equal);
    }

    private double convertTemperature(double value, String from, String to) {

        double celsius;
        switch (from) {
            case "Celcius": celsius = value; break;
            case "Fahrenheit": celsius = (value - 32) * 5.0 / 9.0; break;
            case "Kelvin": celsius = value - 273.15; break;
            case "Reaumur": celsius = value * 5.0 / 4.0; break;
            case "Rankine": celsius = (value - 491.67) * 5.0 / 9.0; break;
            default: celsius = value;
        }
        switch (to) {
            case "Celcius": return celsius;
            case "Fahrenheit": return (celsius * 9.0 / 5.0) + 32;
            case "Kelvin": return celsius + 273.15;
            case "Reaumur": return celsius * 4.0 / 5.0;
            case "Rankine": return (celsius + 273.15) * 9.0 / 5.0;
            default: return celsius;
        }
    }
}
