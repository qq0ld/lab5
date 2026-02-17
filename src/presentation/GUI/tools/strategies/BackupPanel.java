package presentation.GUI.tools.strategies;

import business.VauxHall;
import presentation.GUI.tools.interfaces.ActionPanel;

import javax.swing.*;
import java.awt.*;

public class BackupPanel extends JPanel implements ActionPanel {
    private final JLabel b_label = new JLabel();

    public BackupPanel(CardLayout cardLayout, JPanel mainPanel) {
        super(new BorderLayout());
        VauxHall vh = VauxHall.getInstance();

        JLabel label = new JLabel("Бэкап", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 22));

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.Y_AXIS));

        JButton button1 = new JButton("Сохранить");
        button1.setAlignmentX(Component.CENTER_ALIGNMENT);
        button1.addActionListener(_ -> {
            vh.store();
            b_label.setText("Сохранено");
        });

        JButton button2 = new JButton("Восстановить");
        button2.setAlignmentX(Component.CENTER_ALIGNMENT);
        button2.addActionListener(_ -> {
            vh.restore();
            b_label.setText("Восстановлено");
        });

        b_label.setAlignmentX(Component.CENTER_ALIGNMENT);

        buttonsPanel.add(Box.createVerticalStrut(10));
        buttonsPanel.add(button1);

        buttonsPanel.add(Box.createVerticalStrut(10));
        buttonsPanel.add(button2);

        buttonsPanel.add(Box.createVerticalStrut(10));
        buttonsPanel.add(b_label);

        JButton backButton = new JButton("Назад");
        backButton.addActionListener(_ -> cardLayout.show(mainPanel, "menu"));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.add(backButton);

        this.add(buttonsPanel, BorderLayout.CENTER);
        this.add(bottomPanel, BorderLayout.SOUTH);
    }

    public JButton getButton() {
        JButton button = new JButton("Бэкап");
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        return button;
    }

    public void refresh() {
        b_label.setText("");
    }
}
