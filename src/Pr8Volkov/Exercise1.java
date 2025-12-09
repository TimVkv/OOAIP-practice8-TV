package Pr8Volkov;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Exercise1 {
    private static int milanScore = 0;
    private static int madridScore = 0;
    private static JLabel resultLabel;
    private static JLabel lastScorerLabel;
    private static JLabel winnerLabel;

    public static void main(String args[]) {
        JFrame frame = new JFrame("My Second second GUI");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout()); // Устанавливаем BorderLayout

        resultLabel = new JLabel("Result: 0 X 0", JLabel.CENTER);
        frame.add(resultLabel, BorderLayout.NORTH);
        //создали панель
        JPanel panel = new JPanel();
        //задали свойство панели – цвет фона
        panel.setBackground(Color.WHITE);
        // задали свойство панели размеры
        panel.setPreferredSize(new Dimension(200, 300));

        JButton button1 = new JButton("AC Milan");
        JButton button2 = new JButton("Real Madrid");

        // Добавляем обработчики событий для кнопок
        button1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                milanScore++;
                updateResult("AC Milan");
            }
        });

        button2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                madridScore++;
                updateResult("Real Madrid");
            }
        });

        panel.add(button1);
        panel.add(button2);
        //добавили панель к фрейму
        frame.getContentPane().add(panel);
        //упакуем во фрейм
        frame.pack();
        frame.setVisible(true);

        //Last Scorer и Winner
        JPanel southPanel = new JPanel(new GridLayout(2, 1)); // 2 строки, 1 столбец
        lastScorerLabel = new JLabel("Last Scorer: N/A", JLabel.CENTER);
        winnerLabel = new JLabel("Winner: DRAW", JLabel.CENTER);
        southPanel.add(lastScorerLabel);
        southPanel.add(winnerLabel);
        frame.add(southPanel, BorderLayout.SOUTH);

        frame.pack();
        frame.setVisible(true);
    }

    //Обновление результатов
    private static void updateResult(String lastScorer) {
        resultLabel.setText("Result: " + milanScore + " X " + madridScore);
        lastScorerLabel.setText("Last Scorer: " + lastScorer);

        // Определяем победителя
        if (milanScore > madridScore) {
            winnerLabel.setText("Winner: AC Milan");
        } else if (madridScore > milanScore) {
            winnerLabel.setText("Winner: Real Madrid");
        } else {
            winnerLabel.setText("Winner: DRAW");
        }
    }
}