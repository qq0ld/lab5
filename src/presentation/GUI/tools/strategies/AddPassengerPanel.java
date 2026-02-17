package presentation.GUI.tools.strategies;

import business.Passenger;
import business.Ticket;
import business.VauxHall;
import business.tools.PriceCalculator;
import business.tools.enums.Location;
import business.tools.enums.Tariff;
import business.tools.strategies.LocationPriceStrategy;
import business.tools.strategies.TariffCoefficientStrategy;
import presentation.GUI.tools.interfaces.ActionPanel;

import javax.swing.*;
import java.awt.*;
import java.util.Objects;
import java.util.UUID;

public class AddPassengerPanel extends JPanel implements ActionPanel {
    private final JComboBox<Location> mesto = new JComboBox<>(Location.values());
    private final JComboBox<Tariff> tariff = new JComboBox<>(Tariff.values());
    private final JTextField name = new JTextField(15);
    private final JLabel checkLabel = new JLabel();
    private final JLabel submitLabel = new JLabel();

    public AddPassengerPanel(CardLayout cardLayout, JPanel mainPanel) {
        super(new BorderLayout());

        VauxHall vh = VauxHall.getInstance();

        JPanel formPanel = new JPanel();
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));

        JPanel row1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row1.add(new JLabel("Локация:"));
        row1.add(mesto);
        row1.setMaximumSize(new Dimension(Integer.MAX_VALUE, row1.getPreferredSize().height));
        formPanel.add(row1);

        JPanel row2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row2.add(new JLabel("Тариф:"));
        row2.add(tariff);
        row2.setMaximumSize(new Dimension(Integer.MAX_VALUE, row2.getPreferredSize().height));
        formPanel.add(row2);

        JPanel row3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row3.add(new JLabel("Имечко:"));
        row3.add(name);
        row3.setMaximumSize(new Dimension(Integer.MAX_VALUE, row3.getPreferredSize().height));
        formPanel.add(row3);

        JPanel row4 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton checkButton = new JButton("Узнать цену");
        row4.add(checkButton);
        row4.add(checkLabel);
        row4.setMaximumSize(new Dimension(Integer.MAX_VALUE, row4.getPreferredSize().height));
        formPanel.add(row4);

        JPanel row5 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton submitButton = new JButton("Создать");
        row5.add(submitButton);
        row5.add(submitLabel);
        row5.setMaximumSize(new Dimension(Integer.MAX_VALUE, row5.getPreferredSize().height));
        formPanel.add(row5);

        checkButton.addActionListener(_ -> {
            LocationPriceStrategy locationStrategy = new LocationPriceStrategy();
            TariffCoefficientStrategy tariffStrategy = new TariffCoefficientStrategy();
            @SuppressWarnings("DataFlowIssue")
            int totalPrice = (new PriceCalculator(locationStrategy, tariffStrategy)).calculatePrice(
                    mesto.getSelectedItem().toString(),
                    tariff.getSelectedItem().toString()
            );
            checkLabel.setText(String.valueOf(totalPrice));
        });

        submitButton.addActionListener(_ -> {
            if (Objects.equals(name.getText(), "")) {
                submitLabel.setText("Введите имя");
                return;
            }
            if ((100 - vh.getPassengers().size()) <= 0) {
                submitLabel.setText("Билетов больше нет!!!");
                return;
            }
            LocationPriceStrategy locationStrategy = new LocationPriceStrategy();
            TariffCoefficientStrategy tariffStrategy = new TariffCoefficientStrategy();
            @SuppressWarnings("DataFlowIssue")
            int totalPrice = (new PriceCalculator(locationStrategy, tariffStrategy)).calculatePrice(
                    mesto.getSelectedItem().toString(),
                    tariff.getSelectedItem().toString()
            );
            Ticket ticket = new Ticket(
                    tariff.getSelectedItem().toString(),
                    mesto.getSelectedItem().toString(),
                    totalPrice
            );
            String uuid = UUID.randomUUID().toString();
            Passenger passenger = new Passenger(
                    name.getText(),
                    uuid,
                    ticket.getMesto(),
                    ticket.getPrice(),
                    ticket
            );
            vh.getPassengers().add(passenger);
            submitLabel.setText(String.format("Добавлен: %s", uuid));
        });

        formPanel.setFont(new Font("Arial", Font.BOLD, 22));

        JButton backButton = new JButton("Назад");
        backButton.addActionListener(_ -> cardLayout.show(mainPanel, "menu"));

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        bottomPanel.add(backButton);

        this.add(formPanel, BorderLayout.CENTER);
        this.add(bottomPanel, BorderLayout.SOUTH);
    }

    public JButton getButton() {
        JButton button = new JButton("Добавить пассажира");
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        return button;
    }

    public void refresh() {
        mesto.setSelectedIndex(0);
        tariff.setSelectedIndex(0);
        name.setText("");
        checkLabel.setText("");
        submitLabel.setText("");
    }
}
