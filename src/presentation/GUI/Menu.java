package presentation.GUI;

import presentation.GUI.tools.interfaces.ActionPanel;
import presentation.GUI.tools.strategies.*;

import java.util.List;
import javax.swing.*;
import java.awt.*;
import java.util.concurrent.atomic.AtomicInteger;


public class Menu {
    public static void menu() {
        SwingUtilities.invokeLater(() -> new Menu().init());
    }

    private void init() {
        JFrame frame = new JFrame("Menu");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1280, 720);

        CardLayout cardLayout = new CardLayout();
        JPanel mainPanel = new JPanel(cardLayout);

        JPanel layoutPannel = new JPanel(new GridBagLayout());
        mainPanel.add(layoutPannel, "menu");

        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new BoxLayout(buttonsPanel, BoxLayout.Y_AXIS));

        List<JPanel> panels = List.of(
                new AboutPanel(cardLayout, mainPanel),
                new AddPassengerPanel(cardLayout, mainPanel),
                new TicketsLeftPanel(cardLayout, mainPanel),
                new ListPassengersPanel(cardLayout, mainPanel),
                new BackupPanel(cardLayout, mainPanel),
                new ExitPanel(cardLayout, mainPanel)
        );

        AtomicInteger gen = new AtomicInteger();
        panels.forEach(panel -> {
            String panelName = String.format("actionPanel%d", gen.getAndIncrement());
            JButton button = ((ActionPanel) panel).getButton();
            buttonsPanel.add(Box.createVerticalStrut(10));
            buttonsPanel.add(button);
            mainPanel.add(panel, panelName);
            button.addActionListener(_ -> {
                ((ActionPanel) panel).refresh();
                cardLayout.show(mainPanel, panelName);
            });
        });
        layoutPannel.add(buttonsPanel);

        frame.add(mainPanel);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
