package presentation.GUI.tools.strategies;

import business.Passenger;
import business.VauxHall;
import presentation.GUI.tools.interfaces.ActionPanel;

import javax.swing.*;
import java.awt.*;

public class ListPassengersPanel extends JPanel implements ActionPanel {
    private final JTextArea area = new JTextArea();

    public ListPassengersPanel(CardLayout cardLayout, JPanel mainPanel) {
        super(new BorderLayout());

        VauxHall vh = VauxHall.getInstance();
        area.append("Список пассажиров: \n");
        for (Passenger p : vh.getPassengers()) {
            area.append(String.format("%s |\n ", p.toString()));
        }

        area.setFont(new Font("Arial", Font.BOLD, 22));
        JScrollPane scrollPane = new JScrollPane(area);

        JButton backButton = new JButton("Назад");
        backButton.addActionListener(_ -> cardLayout.show(mainPanel, "menu"));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.add(backButton);

        this.add(scrollPane, BorderLayout.CENTER);
        this.add(bottomPanel, BorderLayout.SOUTH);
    }

    public JButton getButton() {
        JButton button = new JButton("Список пассажиров");
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        return button;
    }

    public void refresh() {
        VauxHall vh = VauxHall.getInstance();
        area.setText("");
        area.append("Список пассажиров: \n");
        for (Passenger p : vh.getPassengers()) {
            area.append(String.format("%s |\n ", p.toString()));
        }
    }
}
