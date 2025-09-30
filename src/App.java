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
        
        Button[] numberButtons = new Button[11];
        int x = 30;
        int y = 120;
        int width = 60;
        int height = 60;
        int steps = 0;
        for (int i = 1; i <= 9; i++) {
            numberButtons[i] = new Button(String.valueOf(i));
            numberButtons[i].setBounds(x, y, width, height);

            frame.add(numberButtons[i]);

            x += width + 30;
            steps += 1;

            if (steps >= 3) {
                y += height + 30;
                x = 30;
                steps = 0;
            }
        }

        numberButtons[0] = new Button("0");
        numberButtons[0].setBounds(30 + width + 30, y, width, height);
        frame.add(numberButtons[0]);

        frame.setSize(300, 480);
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
