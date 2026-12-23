package view;

import javax.swing.*;
import java.awt.*;
import model.*;
import data.DataStore;
import controller.CompanySupervisorController;

public class RoleSelection extends JPanel {
    public RoleSelection() {
        setLayout(new BorderLayout(12, 16));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        JLabel title = new JLabel("Industrial Training Management System");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 19f));
        add(title, BorderLayout.NORTH);
        JComboBox<User> accounts = new JComboBox<>(DataStore.getInstance().users.toArray(User[]::new));
        add(accounts, BorderLayout.CENTER);
        JButton open = new JButton("Preview sample account");
        open.addActionListener(e -> preview((User) accounts.getSelectedItem()));
        add(open, BorderLayout.SOUTH);
    }

    // Replace the previews with each team member's dashboard.
    private void preview(User user) {
        String message = user.toString();
        if (user instanceof CompanySupervisor supervisor) {
            var placements = new CompanySupervisorController().getPlacements(supervisor);
            message += "\nAssigned interns: " + placements.size();
            for (Placement p : placements) message += "\n" + p.getStudent().getName();
        } else {
            message += "\nDashboard coming soon";
        }
        JOptionPane.showMessageDialog(this, message);
    }
}
