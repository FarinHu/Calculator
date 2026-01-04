import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Calculator implements ActionListener {
    JFrame frame;
    JTextField textField;
    JButton[] numbers = new JButton[10];
    JButton[] actions = new JButton[9];
    JButton addButton , subButton , multiButton , divButton;
    JButton unzButton , equalButton , delete , clearall , minumb;
    JPanel panel;
    double number1= 0, number2=0, equal=0;
    char sign;



    Calculator(){
        frame = new JFrame("Calculator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(420 , 550);
        frame.setLayout(null);
        textField = new JTextField();
        textField.setBounds(50,25,300,50);

        textField.setEditable(false); //to not type manually
        actions[0] = (addButton = new JButton("+"));
        actions[1] = (subButton = new JButton("-"));
        actions[2] = (multiButton = new JButton("×"));
        actions[3] = (divButton = new JButton("÷"));
        actions[4] = (unzButton = new JButton("."));
        actions[5] = (equalButton = new JButton("="));
        actions[6] = (delete = new JButton("Delete"));
        actions[7] = (clearall = new JButton("Clear"));
        actions[8] = (minumb = new JButton("[-]"));
        for(int i =0;i<9;i++){
            actions[i].addActionListener(this);
            actions[i].setFocusable(false);
        }
        for(int i = 0 ; i < 10 ; i++){
            numbers[i] = new JButton(String.valueOf(i));
            numbers[i].addActionListener(this);
            numbers[i].setFocusable(false);
        }
        minumb.setBounds(50,430,100,50);
        delete.setBounds(150,430,100,50);
        clearall.setBounds(250,430,100,50);
        panel = new JPanel();
        panel.setBounds(50 , 100 , 300 , 300);
        panel.setLayout(new GridLayout(4,4, 10, 10));
        panel.setBackground(Color.CYAN);

       panel.add(numbers[1]);
       panel.add(numbers[2]);
       panel.add(numbers[3]);
       panel.add(addButton);
       panel.add(numbers[4]);
       panel.add(numbers[5]);
       panel.add(numbers[6]);
       panel.add(subButton);
       panel.add(numbers[7]);
       panel.add(numbers[8]);
       panel.add(numbers[9]);
       panel.add(multiButton);

       panel.add(divButton);
       panel.add(numbers[0]);
       panel.add(unzButton);
       panel.add(equalButton);

        frame.add(panel);
        frame.add(delete);
        frame.add(clearall);
        frame.add(textField);
        frame.add(minumb);
        frame.setVisible(true);
    }
    public static void main(String[] args) {
        Calculator clc = new Calculator();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        for (int i = 0; i < 10; i++) {
            if (e.getSource() == numbers[i])
                textField.setText(textField.getText().concat(String.valueOf(i)));

        }
        if (e.getSource() == unzButton)
            textField.setText(textField.getText().concat("."));
        if(e.getSource() == addButton){
            number1 = Double.parseDouble(textField.getText());
            sign = '+';
            textField.setText("");
        }
        if(e.getSource() == subButton){
            number1 = Double.parseDouble(textField.getText());
            sign = '-';
            textField.setText("");
        }
        if(e.getSource() == multiButton){
            number1 = Double.parseDouble(textField.getText());
            sign = '×';
            textField.setText("");
        }
        if(e.getSource() == divButton){
            number1 = Double.parseDouble(textField.getText());
            sign = '÷';
            textField.setText("");
        }
        if(e.getSource() == equalButton){
            number2 = Double.parseDouble(textField.getText());
            switch(sign){
                case '+':
                    equal = number1 + number2;
                    break;
                case '-':
                    equal = number1 - number2;
                    break;
                case '×':
                    equal = number1 * number2;
                    break;
                case '÷' :
                    equal = number1 / number2;
                    break;
            }
            textField.setText(String.valueOf(equal));
            number1 = equal;
        }
        if(e.getSource()==clearall){
            textField.setText("");
        }
        if(e.getSource()==delete){
            String string = textField.getText();
            textField.setText("");
            for(int i = 0; i < string.length()-1;i++){
                textField.setText(textField.getText()+string.charAt(i));
            }
        }
        if(e.getSource() == minumb){
            double min = Double.parseDouble(textField.getText());
            min*=-1;
            textField.setText(String.valueOf(min));
        }

    }

}