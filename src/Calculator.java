import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class Calculator implements ActionListener {
    Font buttonFont = new Font("Segoe UI", Font.PLAIN, 32);
    Font labelFont = new Font("Segoe UI", Font.BOLD, 50);

    JFrame jf = new JFrame("Calculator");
    JLabel displayLabel = new JLabel(" ");

    public Calculator() {

        // Frame
        jf.setSize(450, 700);
        jf.setLayout(null);
        jf.setLocationRelativeTo(null);
        jf.getContentPane().setBackground(Color.BLACK);
        jf.setResizable(false);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Display
        displayLabel.setBounds(20, 20, 390, 100);
        displayLabel.setForeground(Color.WHITE);
        displayLabel.setBackground(Color.BLACK);
        displayLabel.setOpaque(true);
        displayLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        displayLabel.setFont(labelFont);
        jf.add(displayLabel);

        // 7,8,9

        JButton sevenButton = new JButton("7");
        sevenButton.setBounds(20,140,80,80);
        sevenButton.setFont(buttonFont);
        sevenButton.addActionListener(this);
        styleNumberButton(sevenButton);
        jf.add(sevenButton);

        JButton eightButton = new JButton("8");
        eightButton.setBounds(115,140,80,80);
        eightButton.setFont(buttonFont);
        eightButton.addActionListener(this);
        styleNumberButton(eightButton);
        jf.add(eightButton);

        JButton nineButton = new JButton("9");
        nineButton.setBounds(210,140,80,80);
        nineButton.setFont(buttonFont);
        nineButton.addActionListener(this);
        styleNumberButton(nineButton);
        jf.add(nineButton);

        // Operators

        JButton divButton = new JButton("/");
        divButton.setBounds(305,140,80,80);
        divButton.setFont(buttonFont);
        divButton.addActionListener(this);
        styleOperatorButton(divButton);
        jf.add(divButton);

        // 4,5,6

        JButton fourButton = new JButton("4");
        fourButton.setBounds(20,235,80,80);
        fourButton.setFont(buttonFont);
        fourButton.addActionListener(this);
        styleNumberButton(fourButton);
        jf.add(fourButton);

        JButton fiveButton = new JButton("5");
        fiveButton.setBounds(115,235,80,80);
        fiveButton.setFont(buttonFont);
        fiveButton.addActionListener(this);
        styleNumberButton(fiveButton);
        jf.add(fiveButton);

        JButton sixButton = new JButton("6");
        sixButton.setBounds(210,235,80,80);
        sixButton.setFont(buttonFont);
        sixButton.addActionListener(this);
        styleNumberButton(sixButton);
        jf.add(sixButton);

        JButton mulButton = new JButton("x");
        mulButton.setBounds(305,235,80,80);
        mulButton.setFont(buttonFont);
        mulButton.addActionListener(this);
        styleOperatorButton(mulButton);
        jf.add(mulButton);

        // 1,2,3

        JButton oneButton = new JButton("1");
        oneButton.setBounds(20,330,80,80);
        oneButton.setFont(buttonFont);
        oneButton.addActionListener(this);
        styleNumberButton(oneButton);
        jf.add(oneButton);

        JButton twoButton = new JButton("2");
        twoButton.setBounds(115,330,80,80);
        twoButton.setFont(buttonFont);
        twoButton.addActionListener(this);
        styleNumberButton(twoButton);
        jf.add(twoButton);

        JButton threeButton = new JButton("3");
        threeButton.setBounds(210,330,80,80);
        threeButton.setFont(buttonFont);
        threeButton.addActionListener(this);
        styleNumberButton(threeButton);
        jf.add(threeButton);

        JButton minusButton = new JButton("-");
        minusButton.setBounds(305,330,80,80);
        minusButton.setFont(buttonFont);
        minusButton.addActionListener(this);
        styleOperatorButton(minusButton);
        jf.add(minusButton);

        // dot(.) , 0 , =

        JButton dotButton = new JButton(".");
        dotButton.setBounds(20,425,80,80);
        dotButton.setFont(buttonFont);
        dotButton.addActionListener(this);
        styleNumberButton(dotButton);
        jf.add(dotButton);

        JButton zeroButton = new JButton("0");
        zeroButton.setBounds(115,425,80,80);
        zeroButton.setFont(buttonFont);
        zeroButton.addActionListener(this);
        styleNumberButton(zeroButton);
        jf.add(zeroButton);

        JButton equalButton = new JButton("=");
        equalButton.setBounds(210,425,80,80);
        equalButton.setFont(buttonFont);
        equalButton.addActionListener(this);
        styleOperatorButton(equalButton);
        jf.add(equalButton);

        JButton plusButton = new JButton("+");
        plusButton.setBounds(305,425,80,80);
        plusButton.setFont(buttonFont);
        plusButton.addActionListener(this);
        styleOperatorButton(plusButton);
        jf.add(plusButton);

        // Special buttons

        JButton backButton = new JButton("<---");
        backButton.setBounds(20,530,175,80);
        backButton.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        backButton.addActionListener(this);
        styleSpecialButton(backButton);
        jf.add(backButton);

        JButton clearButton = new JButton("Clear");
        clearButton.setBounds(210,530,175,80);
        clearButton.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        clearButton.addActionListener(this);
        styleSpecialButton(clearButton);
        jf.add(clearButton);

        jf.setVisible(true);
    }
    StringBuilder value = new StringBuilder();
    String Value;
    ArrayList <Double> nums = new ArrayList<>();
    boolean lastPressedIsAnOperator = false;
    boolean plus =  false;
    boolean minus = false;
    boolean mul = false;
    boolean div = false;
    boolean lastisequal = false;
    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getActionCommand().equals("Clear")) {
            value.setLength(0);
            Value = "0";
            displayLabel.setText(Value);

        }
        else if (e.getActionCommand().equals("+")) {
            if(!lastPressedIsAnOperator && !plus ) {
                nums.add(Double.parseDouble(Value));
                nums.add(0.0); //even places are used to store the operators, 0 = +
                System.out.println("Last Number: " + nums.get(nums.size() - 2));
                System.out.println(nums);
                displayLabel.setText("+");
                lastPressedIsAnOperator = true;

                plus = true;
                minus = false;
                mul = false;
                div = false;
                lastisequal = false;
            }
            else if (lastPressedIsAnOperator) {
                displayLabel.setText("+");
                nums.remove(nums.size()-1);
                nums.add(0.0);
                System.out.println(nums);
            }

        }
        else if (e.getActionCommand().equals("-")) {
            if (!lastPressedIsAnOperator && !minus) {
                nums.add(Double.parseDouble(Value));
                nums.add(1.0); //even places are used to store the operators, 1 = -
                System.out.println("Last Number: " + nums.get(nums.size() - 2));
                System.out.println(nums);
                displayLabel.setText("-");
                lastPressedIsAnOperator = true;

                plus = false;
                minus = true;
                mul = false;
                div = false;
                lastisequal = false;

            }else if (lastPressedIsAnOperator) {
                displayLabel.setText("-");
                nums.remove(nums.size()-1);
                nums.add(1.0);
                System.out.println(nums);
            }
        }
        else if (e.getActionCommand().equals("x")) {
            if (!lastPressedIsAnOperator && !mul) {
                nums.add(Double.parseDouble(Value));
                nums.add(2.0); //even places are used to store the operators, 2 = x
                System.out.println("Last Number: " + nums.get(nums.size() - 2));
                System.out.println(nums);
                displayLabel.setText("x");
                lastPressedIsAnOperator = true;

                plus = false;
                minus = false;
                mul = true;
                div = false;
                lastisequal = false;

            }
            else if (lastPressedIsAnOperator) {
                displayLabel.setText("x");
                nums.remove(nums.size()-1);
                nums.add(2.0);
                System.out.println(nums);
            }
        }
        else if (e.getActionCommand().equals("/")) {
            if (!lastPressedIsAnOperator && !mul) {
                nums.add(Double.parseDouble(Value));
                nums.add(3.0); //even places are used to store the operators, 3 = /
                System.out.println("Last Number: " + nums.get(nums.size() - 2));
                System.out.println(nums);
                displayLabel.setText("/");
                lastPressedIsAnOperator = true;

                plus = false;
                minus = false;
                mul = false;
                div = true;
                lastisequal = false;

            }
            else if (lastPressedIsAnOperator) {
                displayLabel.setText("/");
                nums.removeLast();
                nums.add(3.0);
                System.out.println(nums);
            }
        }
        else if (e.getActionCommand().equals("=")) {
            if(!lastisequal){
                nums.add(Double.parseDouble(Value));
                double ans = answer(nums);
                displayLabel.setText(" " + ans);
                nums.clear();
                Value = String.valueOf(ans);
                value.setLength(0);
                lastisequal = true;
            }
        } else if (e.getActionCommand().equals(".")) {
            long count = Value.chars()
                    .filter(ch -> ch == '.')
                    .count();
            if(count < 1){
                if(lastPressedIsAnOperator){
                    value.setLength(0);
                    value.append(e.getActionCommand());
                    Value = value.toString();
                    displayLabel.setText(Value);
                    lastPressedIsAnOperator = false;
                }else {
                    value.append(e.getActionCommand());
                    Value = value.toString();
                    displayLabel.setText(Value);
                    plus = false;
                    minus = false;
                    mul = false;
                    div = false;
                    lastisequal = false;
                }
            }

        } else if (e.getActionCommand().equals("<---")) {
            if(value.length() <= 1){
                value.setLength(0);
                Value = "0";
                displayLabel.setText(Value);
            }else{
                value.setLength(value.length()-1);
                Value = value.toString();
                displayLabel.setText(Value);
            }
        } else {
            if(lastPressedIsAnOperator){
                value.setLength(0);
                value.append(e.getActionCommand());
                Value = value.toString();
                displayLabel.setText(Value);
                lastPressedIsAnOperator = false;
            }else {
                value.append(e.getActionCommand());
                Value = value.toString();
                displayLabel.setText(Value);
                plus = false;
                minus = false;
                mul = false;
                div = false;
                lastisequal = false;
            }

        }
    }
    Double answer(ArrayList<Double> a) {
        double result = a.get(0);

        for (int i = 1; i < a.size(); i += 2) {
            int operator = a.get(i).intValue();
            double num = a.get(i + 1);

            switch (operator) {
                case 0:
                    result += num;
                    break;

                case 1:
                    result -= num;
                    break;

                case 2:
                    result *= num;
                    break;

                case 3:
                    result /= num;
                    break;

                default:
                    throw new IllegalArgumentException("Unknown operator: " + operator);
            }
        }

        return result;
    }
    private void styleNumberButton(JButton button){
        button.setBackground(new Color(70,70,70));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
    }

    private void styleOperatorButton(JButton button){
        button.setBackground(new Color(255,149,0));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
    }

    private void styleSpecialButton(JButton button){
        button.setBackground(new Color(170,170,170));
        button.setForeground(Color.BLACK);
        button.setFocusPainted(false);
        button.setBorderPainted(false);
    }

    // Ividam Vare Vannen Thanks!
    // Thanks, You've made it this far!
}
