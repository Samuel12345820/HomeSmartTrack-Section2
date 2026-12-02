package com.mycompany.homesmarttrack;

import costs.CostMenuForm;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Main menu for my individual submission. Only opens my section.
 *
 * @author Samuel Sharpe
 */
public class MainMenu extends JFrame {

    public MainMenu() {
        setTitle("HomeSmartTrack");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel title = new JLabel("HomeSmartTrack - Main Menu", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.PLAIN, 24));
        title.setBorder(BorderFactory.createEmptyBorder(30, 10, 20, 10));

        // shows how many records are saved, from CostManager
        CostMenuForm costMenu = new CostMenuForm();
        JLabel summary = new JLabel("Cost Summary: " + costMenu.getSummary(), SwingConstants.CENTER);
        costMenu.dispose();

        JButton costButton = new JButton("Electricity Cost Calculator");
        costButton.addActionListener(e -> openCostSection());

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 20));
        buttonPanel.add(costButton);

        add(title, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(summary, BorderLayout.SOUTH);
        summary.setBorder(BorderFactory.createEmptyBorder(0, 10, 30, 10));

        setSize(500, 300);
        setLocationRelativeTo(null);
    }

    private void openCostSection() {
        CostMenuForm form = new CostMenuForm();
        form.setLocationRelativeTo(this);
        form.setVisible(true);
        this.dispose();
    }
}
