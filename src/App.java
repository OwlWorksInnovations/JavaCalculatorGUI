import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class App {
    public static void main(String[] args) throws Exception {
        Frame frame = new Frame("Calculator");

        Label label = new Label("Enter a sum");
        label.setAlignment(Label.CENTER);
        label.setBounds(30, 40, 240, 40);
        label.setBackground(new Color(220, 220, 220));
        frame.add(label);
        
        TextField textField = new TextField();
        textField.setBounds(30, 90, 240, 30);
        frame.add(textField);

        String[] btnLabels = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", "+", "=", "C"
        };
        Button[] buttons = new Button[btnLabels.length];
        int btnWidth = 60;
        int btnHeight = 50;
        int startX = 30;
        int startY = 140;
        int gap = 10;
        for (int i = 0; i < btnLabels.length; i++) {
            buttons[i] = new Button(btnLabels[i]);
            int row = i / 4;
            int col = i % 4;
            int bx = startX + col * (btnWidth + gap);
            int by = startY + row * (btnHeight + gap);
            buttons[i].setBounds(bx, by, btnWidth, btnHeight);
            frame.add(buttons[i]);
        }
        for (int i = 0; i < btnLabels.length; i++) {
            final String btnLabel = btnLabels[i];
            if (btnLabel.matches("[0-9]")) {
                buttons[i].addActionListener(e -> {
                    textField.setText(textField.getText() + btnLabel);
                });
            } else if (btnLabel.equals("+")) {
                buttons[i].addActionListener(e -> {
                    textField.setText(textField.getText() + "+");
                });
            } else if (btnLabel.equals("-")) {
                buttons[i].addActionListener(e -> {
                    textField.setText(textField.getText() + "-");
                });
            } else if (btnLabel.equals("*")) {
                buttons[i].addActionListener(e -> {
                    textField.setText(textField.getText() + "*");
                });
            } else if (btnLabel.equals("/")) {
                buttons[i].addActionListener(e -> {
                    textField.setText(textField.getText() + "/");
                });
            } else if (btnLabel.equals("C")) {
                buttons[i].addActionListener(e -> {
                    textField.setText("");
                });
            } else if (btnLabel.equals("=")) {
                buttons[i].addActionListener(e -> {
                    String expr = textField.getText();
                    try {
                        expr = expr.replaceAll("[^0-9+\\-*/]", ""); // sanitize
                        int result = eval(expr);
                        textField.setText(String.valueOf(result));
                    } catch (Exception ex) {
                        textField.setText("Error");
                    }
                });
            }
        }

    frame.setSize(320, 480);
        frame.setLayout(null);
        frame.setVisible(true);

        frame.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    public static int eval(String expr) {
        expr = expr.replaceAll("\\s+", "");
        if (expr.contains("+")) {
            String[] parts = expr.split("\\+");
            if (parts.length == 2) {
                return Integer.parseInt(parts[0]) + Integer.parseInt(parts[1]);
            }
        } else if (expr.contains("-")) {
            String[] parts = expr.split("-");
            if (parts.length == 2) {
                return Integer.parseInt(parts[0]) - Integer.parseInt(parts[1]);
            }
        } else if (expr.contains("*")) {
            String[] parts = expr.split("\\*");
            if (parts.length == 2) {
                return Integer.parseInt(parts[0]) * Integer.parseInt(parts[1]);
            }
        } else if (expr.contains("/")) {
            String[] parts = expr.split("/");
            if (parts.length == 2) {
                return Integer.parseInt(parts[0]) / Integer.parseInt(parts[1]);
            }
        }
        throw new IllegalArgumentException("Invalid expression");
    }

// ...existing code...
}
