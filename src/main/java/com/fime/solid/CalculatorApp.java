package com.fime.solid;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * This class represents a simple calculator UI.
 * 
 * ✅ It sets up user input fields, a button, and a result display.
 * ❌ However, it currently mixes UI logic with business logic.
 * 
 * Question: 
         - Should UI-related logic (layout, components) be separate from event handling?
 *       - Does this class follow the MVC pattern effectively?
 *       - What refactoring techniques could improve readability and maintainability?
 */
public class CalculatorApp extends JFrame {
    private JTextField input1, input2, result;
    private JButton addButton;

    /**
     * Initializes the calculator UI.
     * 
     * Question: 
             - Is the level of abstraction in this constructor appropriate?
     *       - Would extracting UI setup into separate methods improve clarity?
     *       - How does this impact maintainability if more features are added?
     */
    public CalculatorApp() {
        setTitle("Calculator");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        input1 = new JTextField();
        input1.setBounds(50, 20, 80, 30);
        add(input1);

        input2 = new JTextField();
        input2.setBounds(150, 20, 80, 30);
        add(input2);

        addButton = new JButton("Add");
        addButton.setBounds(50, 60, 180, 30);
        add(addButton);

        result = new JTextField();
        result.setBounds(50, 100, 180, 30);
        result.setEditable(false);
        add(result);

        /**
         * Handles button clicks and performs the addition operation.
         * 
         * Question: 
                 - Does business logic belong inside an event listener?
         *       - What happens if we need to add more operations (subtraction, multiplication)?
         *       - How could we make this code more reusable for future features?
         */
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int num1 = Integer.parseInt(input1.getText());
                    int num2 = Integer.parseInt(input2.getText());
                    int sum = num1 + num2;
                    result.setText(String.valueOf(sum));
                } catch (NumberFormatException ex) {
                    result.setText("Invalid input");
                }
            }
        });
    }

    /**
     * Entry point for the application.
     * 
     * Question: 
             - How could we modify this to allow testing without launching the UI?
     *       - Should the UI setup be handled in a separate class?
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CalculatorApp().setVisible(true));
    }
}
