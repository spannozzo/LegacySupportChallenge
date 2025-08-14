package com.fime.solid;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * This class follows the MVC pattern for a Swing-based calculator.
 *
 * ✅ Now supports both addition (+) and subtraction (-).
 * ✅ Easily extendable for more operations in the future.
 * ✅ UI and logic remain decoupled for better maintainability.
 */
public class CalculatorApp {

    // Model (Handles Business Logic)
    static class CalculatorModel {
        /**
         * Performs calculations based on the operation type.
         *
         * TODO: - Should we use an enum or a Strategy Pattern for more flexibility?
         */
        public int calculate(int num1, int num2, String operation) {
            switch (operation) {
                case "ADD":
                    return num1 + num2;
                case "SUBTRACT":
                    return num1 - num2;
                default:
                    throw new IllegalArgumentException("Invalid operation");
            }
        }
    }

    // View (Handles UI)
    static class CalculatorView extends JFrame {
        private JTextField input1, input2, result;
        private JButton addButton, subtractButton;

        /**
         * Initializes the UI components.
         */
        public CalculatorView() {
            setTitle("Calculator");
            setSize(300, 250);
            setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            setLayout(null);
            initializeComponents();
        }

        /**
         * Sets up the UI components.
         *
         * TODO: - Would a GridLayout be better than absolute positioning?
         */
        private void initializeComponents() {
            input1 = new JTextField();
            input1.setBounds(50, 20, 80, 30);
            add(input1);

            input2 = new JTextField();
            input2.setBounds(150, 20, 80, 30);
            add(input2);

            addButton = new JButton("Add");
            addButton.setBounds(50, 60, 80, 30);
            add(addButton);

            subtractButton = new JButton("Subtract");
            subtractButton.setBounds(150, 60, 80, 30);
            add(subtractButton);

            result = new JTextField();
            result.setBounds(50, 110, 180, 30);
            result.setEditable(false);
            add(result);
        }

        /**
         * Returns the first input value.
         */
        public String getInput1() {
            return input1.getText();
        }

        /**
         * Returns the second input value.
         */
        public String getInput2() {
            return input2.getText();
        }

        /**
         * Displays the result in the UI.
         */
        public void setResult(String value) {
            result.setText(value);
        }

        /**
         * Adds an event listener for the addition button.
         */
        public void addAdditionListener(ActionListener listener) {
            addButton.addActionListener(listener);
        }

        /**
         * Adds an event listener for the subtraction button.
         */
        public void addSubtractionListener(ActionListener listener) {
            subtractButton.addActionListener(listener);
        }
    }

    // Controller (Manages Interaction Between Model and View)
    static class CalculatorController {
        private final CalculatorView view;
        private final CalculatorModel model;

        public CalculatorController(CalculatorView view, CalculatorModel model) {
            this.view = view;
            this.model = model;
            attachListeners();
        }

        /**
         * Attaches event listeners for each operation.
         *
         * TODO: - Should we generalize this using a single method for event handling?
         */
        private void attachListeners() {
            view.addAdditionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    performCalculation("ADD");
                }
            });

            view.addSubtractionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    performCalculation("SUBTRACT");
                }
            });
        }

        /**
         * Performs the selected calculation and updates the UI.
         *
         * TODO: - Can we make this dynamic to support more operations without modifying this method?
         */
        private void performCalculation(String operation) {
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

    // Main Application Entry Point
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CalculatorView view = new CalculatorView();
            CalculatorModel model = new CalculatorModel();
            new CalculatorController(view, model);
            view.setVisible(true);
        });
    }
}
