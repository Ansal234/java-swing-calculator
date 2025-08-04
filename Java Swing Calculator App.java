    // AUTHOR: ANSAL MUHAMMED
    // DATE : 19 -04- 2023
    // PROGRAMME : ASSIGNMENT 5
    // DESCRIPTON: This is a Java calculator with a basic Swing interface.
    // It has text areas for input, buttons for simple activities, and a label to indicate the outcome.
    // It verifies input, runs operations, updates the result label, and adjusts the colours of the buttons. 
    //It makes use of the ActionListener interface and contains input validation assistance functions.

    
    
    import javax.swing.*;
    import java.awt.*;
    import java.awt.event.ActionEvent;
    import java.awt.event.ActionListener;
    
    public class SimpleCalculator implements ActionListener {
            // UI components
            private JFrame frme;
            private JPanel pnel;
            private JTextField field_num_1;
            private JTextField field_num_2;
            private JTextArea label_result; // Updated to JTextArea
            private JButton add_bttn;
            private JButton subtrt_bttn;
            private JButton multpli_bttn;
            private JButton dvde_bttn;
        
            public SimpleCalculator() {
                // Set up UI components
                frme = new JFrame("Simple Calculator");
                pnel = new JPanel();
                field_num_1 = new JTextField(10);
                field_num_2 = new JTextField(10);
                // Updated to JTextAr
                label_result = new JTextArea("Result"); 
                add_bttn = new JButton("Add");
                subtrt_bttn = new JButton("Subtract");
                multpli_bttn = new JButton("Multiply");
                dvde_bttn = new JButton("Divide");
        
                // Configure the layout manager for the panel
                pnel.setLayout(new FlowLayout());
                label_result.setPreferredSize(new Dimension(100, 50));
        
                // Panel components should be added
                pnel.add(new JLabel("Number 1:"));
                pnel.add(field_num_1);
                pnel.add(new JLabel("Number 2:"));
                pnel.add(field_num_2);
                pnel.add(add_bttn);
                pnel.add(subtrt_bttn);
                pnel.add(multpli_bttn);
                pnel.add(dvde_bttn);
                pnel.add(label_result);
        
                // Button action listeners should be added

                add_bttn.addActionListener(this);
                subtrt_bttn.addActionListener(this);
                multpli_bttn.addActionListener(this);
                dvde_bttn.addActionListener(this);
        
                // Add a panel to the frame and configure the frame's attributes
                frme.add(pnel);
                frme.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frme.pack();
                frme.setVisible(true);
            }
        
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == add_bttn) {
                    performOperation(Operation.ADDITION);
                } else if (e.getSource() == subtrt_bttn) {
                    performOperation(Operation.SUBTRACTION);
                } else if (e.getSource() == multpli_bttn) {
                    performOperation(Operation.MULTIPLICATION);
                } else if (e.getSource() == dvde_bttn) {
                    performOperation(Operation.DIVISION);
                }
            }
        
            private void performOperation(Operation operation) {
                //Check the input

                String num1Str = field_num_1.getText();
                String num2Str = field_num_2.getText();
                if (!isNumeric(num1Str) || !isNumeric(num2Str)) {
                    label_result.setText("Error: Invalid input");
                    label_result.setForeground(Color.RED);
                    return;
                }
        
                // Input should be parsed
                double num1 = Double.parseDouble(num1Str);
                double num2 = Double.parseDouble(num2Str);
        
                //Execute the procedure and update the outcome label
                double result;
                String operator;
                operator="";
                switch (operation) {
                    case ADDITION:
                        result = num1 + num2;
                        operator = "+";
                        break;
                    case SUBTRACTION:
                        result = num1 - num2;
                        operator = "-";
                        break;
                    case MULTIPLICATION:
                        result = num1 * num2;
                        operator = "*";
                        break;
                    case DIVISION:
                        if (num2 == 0) {
                            label_result.setText("Error: Division by zero");
                            label_result.setForeground(Color.RED);
                            return;
                        }
                        result = num1 / num2;
                        operator = "/";
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid operation");
                }
                label_result.setText("Result: " + result);
                label_result.setForeground(Color.GREEN);
        
                // Colours of reset buttons
                add_bttn.setBackground(Color.WHITE);
                subtrt_bttn.setBackground
        
                (Color.WHITE);
                multpli_bttn.setBackground(Color.WHITE);
                dvde_bttn.setBackground(Color.WHITE);

                    
        JButton pressedButton = null;
        if (operation == Operation.ADDITION) {
            pressedButton = add_bttn;
        } else if (operation == Operation.SUBTRACTION) {
            pressedButton = subtrt_bttn;
        } else if (operation == Operation.MULTIPLICATION) {
            pressedButton = multpli_bttn;
        } else if (operation == Operation.DIVISION) {
            pressedButton = dvde_bttn;
        }

        if (pressedButton != null) {
            pressedButton.setBackground(Color.LIGHT_GRAY);
        }
    }

    private boolean isNumeric(String str) {
        try {
            Double.parseDouble(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SimpleCalculator());
    }

    private enum Operation {
        ADDITION,
        SUBTRACTION,
        MULTIPLICATION,
        DIVISION
    }

}
