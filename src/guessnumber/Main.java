package guessnumber;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class Main {

    private static int secretNumber;
    private static int attempts;

    public static void main(String[] args) {

        Random random = new Random();
        secretNumber = random.nextInt(100) + 1;
        attempts = 0;

        JFrame frame = new JFrame("Угадай число");
        frame.setSize(400, 250);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1, 10, 10));

        JLabel titleLabel = new JLabel("Угадайте число от 1 до 100", SwingConstants.CENTER);

        JTextField inputField = new JTextField();

        JButton checkButton = new JButton("Проверить");

        JLabel resultLabel = new JLabel("Введите число", SwingConstants.CENTER);

        JLabel attemptsLabel = new JLabel("Попыток: 0", SwingConstants.CENTER);

        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        panel.add(titleLabel);
        panel.add(inputField);
        panel.add(checkButton);
        panel.add(resultLabel);
        panel.add(attemptsLabel);

        frame.add(panel);

        checkButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                try {
                    int userNumber = Integer.parseInt(inputField.getText());

                    attempts++;
                    attemptsLabel.setText("Попыток: " + attempts);

                    if (userNumber < secretNumber) {
                        resultLabel.setText("Больше");
                    } else if (userNumber > secretNumber) {
                        resultLabel.setText("Меньше");
                    } else {
                        resultLabel.setText("Угадал!");
                        JOptionPane.showMessageDialog(frame,
                                "Вы угадали число за " + attempts + " попыток!");

                        secretNumber = new Random().nextInt(100) + 1;
                        attempts = 0;
                        attemptsLabel.setText("Попыток: 0");
                    }

                    inputField.setText("");

                } catch (NumberFormatException ex) {
                    resultLabel.setText("Введите число!");
                }
            }
        });

        frame.setVisible(true);
    }
}