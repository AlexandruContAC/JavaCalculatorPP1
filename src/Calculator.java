import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.*;
import java.util.Stack;

public class Calculator extends JFrame implements ActionListener {
    Stack<String> s;
    StringBuilder rez, exp;
    JButton digits[] = {new JButton(" 0 "), new JButton(" 1 "), new JButton(" 2 "), new JButton(" 3 "), new JButton(" 4 "), new JButton(" 5 "), new JButton(" 6 "), new JButton(" 7 "), new JButton(" 8 "), new JButton(" 9 ")};
    JButton operators[] = {new JButton(" + "), new JButton(" - "), new JButton(" * "), new JButton(" / "), new JButton(" ( "), new JButton(" ) "), new JButton(" = "), new JButton(" C ")};
    String oper_values[] = {"+", "-", "*", "/", "=", "", "(", ")"};
    JTextField area;
    char operator;


    public static void main(String[] args) {
        Calculator calculator = new Calculator();
        //calculator.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public Calculator() {
        Font myFont = new Font("SansSerif", Font.BOLD, 20);
        s = new Stack<>();
        rez = new StringBuilder();
        exp = new StringBuilder();
        //area.setBorder(BorderFactory.createEmptyBorder(0, 0, 100, 0));
        JFrame frame = new JFrame();
        frame.setSize(500, 550);
        frame.setTitle("Calculator");
        frame.setResizable(false);
        frame.setVisible(true);
        //frame.setLayout(new GridLayout(2,1,10,10));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        area = new JTextField();
        area.setBounds(50, 25, 386, 50);
        area.setFont(myFont);

        frame.add(area);


        JPanel buttonpanel = new JPanel();
        buttonpanel.setBorder(BorderFactory.createEmptyBorder(100, 50, 50, 50));
        buttonpanel.setLayout(new GridLayout(6, 3, 10, 10));
        buttonpanel.setFont(myFont);
        //buttonpanel.setFocusable(false);
        for (int i = 0; i < 10; i++) {
            buttonpanel.add(digits[i]);
            digits[i].setFocusable(false);
            digits[i].setFont(myFont);
        }


        for (int i = 0; i < 8; i++) {
            buttonpanel.add(operators[i]);
            operators[i].setFont(myFont);
        }


        frame.add(buttonpanel);


        area.setForeground(Color.BLACK);
        area.setBackground(Color.WHITE);
        //area.setLineWrap(true);
        //area.setWrapStyleWord(true);
        area.setEditable(false);

        for (int i = 0; i < 10; i++) {
            digits[i].addActionListener(this);
        }
        for (int i = 0; i < 8; i++) {
            operators[i].addActionListener(this);
        }

    }

    @Override
    //JButton operators[] = {new JButton(" + "),
    // new JButton(" - "),
    // new JButton(" * "),
    // new JButton(" / "),
    // new JButton(" ( "),
    // new JButton(" ) "),
    // new JButton(" = "),
    // new JButton(" C ")};
    public void actionPerformed(ActionEvent e) {
        for (int i = 0; i < 10; i++) {
            if (e.getSource() == digits[i]) {
                area.setText(area.getText().concat(String.valueOf(i)));
                exp.append(String.valueOf(i));
            }
        }
        for (int i = 0; i < 6; i++) {
            if (e.getSource() == operators[i]) {
                String opText = operators[i].getText().trim();
                area.setText(area.getText() + opText);
                exp.append(opText);
                return;
            }
        }
        if (e.getSource() == operators[7]) {
            area.setText("");
            exp.setLength(0);
            s.clear();
            return;
        }

        if (e.getSource() == operators[6]) {
            System.out.println(exp);
            int len = exp.length();
            for (int i = 0; i < len; i++) {
                if (exp.charAt(i) >= '0' && exp.charAt(i) <= '9') {
                    rez.append(exp.charAt(i));
                } else operate_stack(String.valueOf(exp.charAt(i)));
            }
            last_check();
            System.out.println(rez);
            evalExp();
        }
    }

    public void evalExp()
    {
        Stack<Double> stack = new Stack<>();

        for (int i = 0; i < rez.length(); i++) {
            char c = rez.charAt(i);

            if (c >= '0' && c <= '9') {
                stack.push((double)c - '0');
            } else {
                double t2 = stack.pop();
                double t1 = stack.pop();

                switch (c) {
                    case '+': stack.push(t1 + t2); break;
                    case '-': stack.push(t1 - t2); break;
                    case '*': stack.push(t1 * t2); break;
                    case '/': stack.push(t1 / t2); break;
                }
            }
        }
        // The final result is the only thing left in the stack
        area.setText(String.valueOf(stack.pop()));
    }

    public void last_check() {
        while (s.isEmpty() == false) {
            rez.append(String.valueOf(s.peek()));
            s.pop();
        }
    }

    public void operate_stack(String c) {
        //System.out.println(c);
        if (c.equals("(")) // (
        {
            s.push("(");
        } else if (c.equals(")")) // )
        {
            while (!s.peek().equals("(")) {
                rez.append(s.peek());
                s.pop();
            }
            s.pop();
        } else {
            if (c.equals("+") || c.equals("-")) {
                if (s.isEmpty() == false && s.peek().equals("(")) {
                    s.push(c);
                } else {
                    while (s.isEmpty() == false && prioritate(c) <= prioritate(s.peek()) && !s.peek().equals("(")) {
                        rez.append(s.peek());
                        s.pop();
                    }
                    s.push(c);
                }
            } else if (c.equals("*") || c.equals("/")) {
                if (s.isEmpty() == false && s.peek().equals("(")) {
                    s.push(c);
                } else {
                    while (s.isEmpty() == false && prioritate(c) <= prioritate(s.peek()) && !s.peek().equals("(")) {
                        rez.append(s.peek());
                        s.pop();
                    }
                    s.push(c);
                }

            }
        }
    }

    public int prioritate(String c) {
        if (c.equals("+") || c.equals("-"))
            return 1;
        return 2;
    }
}