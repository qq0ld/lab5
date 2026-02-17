package presentation.GUI.tools.strategies;

import business.VauxHall;
import presentation.GUI.tools.interfaces.ActionPanel;

import javax.swing.*;
import java.awt.*;

public class TicketsLeftPanel extends JPanel implements ActionPanel {
    private final JLabel label = new JLabel("", SwingConstants.CENTER);

    public TicketsLeftPanel(CardLayout cardLayout, JPanel mainPanel) {
        super(new BorderLayout());

        VauxHall vh = VauxHall.getInstance();
        label.setText(String.format("Оставшиеся билеты: %d", (100 - vh.getPassengers().size())));
        label.setFont(new Font("Arial", Font.BOLD, 22));

        JButton backButton = new JButton("Назад");
        backButton.addActionListener(_ -> cardLayout.show(mainPanel, "menu"));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.add(backButton);

        this.add(label, BorderLayout.CENTER);
        this.add(bottomPanel, BorderLayout.SOUTH);
    }

    public JButton getButton() {
        JButton button = new JButton("Оставшиеся билеты");
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        return button;
    }

    public void refresh() {
        VauxHall vh = VauxHall.getInstance();
        label.setText(String.format("Оставшиеся билеты: %d", (100 - vh.getPassengers().size())));
    }
}
