package com.fime.solid;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

/**
 * This class follows the MVC pattern for a Swing-based calculator.
 *
 * ✅ Now supports both addition (+) and subtraction (-).
 * ✅ Easily extendable for more operations in the future.
 * ✅ UI and logic remain decoupled for better maintainability.
 */
public class CalculatorApp {

    // --- Model: Strategy Pattern ---
    interface Operation {
        int perform(int num1, int num2);
    }

    static class AddOperation implements Operation {
        @Override
        public int perform(int num1, int num2) {
            return num1 + num2;
        }
    }

    static class SubtractOperation implements Operation {
        @Override
        public int perform(int num1, int num2) {
            return num1 - num2;
        }
    }

    static class CalculatorModel {
        public int calculate(int num1, int num2, Operation operation) {
            return operation.perform(num1, num2);
        }
    }

    // --- View: GridLayout ---
    static class CalculatorView extends JFrame {
        private final JTextField input1 = new JTextField();
        private final JTextField input2 = new JTextField();
        private final JTextField result = new JTextField();
        private final Map<String, JButton> buttons = new HashMap<>();

        public CalculatorView() {
            setTitle("Calculator");
            setSize(300, 250);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLayout(new GridLayout(4, 2, 5, 5)); // 4 rows, 2 cols
            initializeComponents();
        }

        private void initializeComponents() {
            add(new JLabel("Input 1:"));
            add(input1);
            add(new JLabel("Input 2:"));
            add(input2);

            addButton("Add", "ADD");
            addButton("Subtract", "SUBTRACT");

            add(new JLabel("Result:"));
            result.setEditable(false);
            add(result);
        }

        private void addButton(String text, String command) {
            JButton button = new JButton(text);
            button.setActionCommand(command);
            buttons.put(command, button);
            add(button);
        }

        public String getInput1() {
            return input1.getText();
        }

        public String getInput2() {
            return input2.getText();
        }

        public void setResult(String value) {
            result.setText(value);
        }

        public void addOperationListener(ActionListener listener) {
            for (JButton button : buttons.values()) {
                button.addActionListener(listener);
            }
        }
    }

    // --- Controller: Generalized Logic ---
    static class CalculatorController {
        private final CalculatorView view;
        private final CalculatorModel model;
        private final Map<String, Operation> operations = new HashMap<>();

        public CalculatorController(CalculatorView view, CalculatorModel model) {
            this.view = view;
            this.model = model;
            initializeOperations();
            attachListeners();
        }

        private void initializeOperations() {
            operations.put("ADD", new AddOperation());
            operations.put("SUBTRACT", new SubtractOperation());
        }

        private void attachListeners() {
            view.addOperationListener(e -> {
                String operationKey = e.getActionCommand();
                performCalculation(operations.get(operationKey));
            });
        }

        private void performCalculation(Operation operation) {
            if (operation == null) return;
            try {
                int num1 = Integer.parseInt(view.getInput1());
                int num2 = Integer.parseInt(view.getInput2());
                int result = model.calculate(num1, num2, operation);
                view.setResult(String.valueOf(result));
            } catch (NumberFormatException ex) {
                view.setResult("Invalid input");
            }
        }
    }

    // --- Main Application Entry Point ---
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CalculatorView view = new CalculatorView();
            CalculatorModel model = new CalculatorModel();
            new CalculatorController(view, model);
            view.setVisible(true);
        });
    }
}
