package presentation.GUI.tools.strategies;

import presentation.GUI.tools.interfaces.ActionPanel;

import javax.swing.*;
import java.awt.*;

public class ExitPanel extends JPanel implements ActionPanel {
    public ExitPanel(CardLayout cardLayout, JPanel mainPanel) {
        super(new BorderLayout());

        JLabel label = new JLabel("Выход", SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 22));

        JButton backButton = new JButton("Назад");
        backButton.addActionListener(_ -> cardLayout.show(mainPanel, "menu"));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.add(backButton);

        this.add(label, BorderLayout.CENTER);
        this.add(bottomPanel, BorderLayout.SOUTH);
    }

    public JButton getButton() {
        JButton button = new JButton("Выход");
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.addActionListener(_ -> System.exit(0));
        return button;
    }

    public void refresh() {}
}
