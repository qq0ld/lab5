package presentation.GUI.tools.strategies;

import business.VauxHall;
import presentation.GUI.tools.interfaces.ActionPanel;

import javax.swing.*;
import java.awt.*;

public class AboutPanel extends JPanel implements ActionPanel {
    private final JTextArea area = new JTextArea();

    public AboutPanel(CardLayout cardLayout, JPanel mainPanel) {
        super(new BorderLayout());

        VauxHall vh = VauxHall.getInstance();
        area.setText(vh.toString());
        area.setFont(new Font("Arial", Font.BOLD, 22));

        JButton backButton = new JButton("Назад");
        backButton.addActionListener(_ -> cardLayout.show(mainPanel, "menu"));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.add(backButton);

        this.add(area, BorderLayout.CENTER);
        this.add(bottomPanel, BorderLayout.SOUTH);
    }

    public JButton getButton() {
        JButton button = new JButton("О вокзале");
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        return button;
    }

    public void refresh() {
        VauxHall vh = VauxHall.getInstance();
        area.setText(vh.toString());
    }
}
