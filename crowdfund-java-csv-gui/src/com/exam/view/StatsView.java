package com.exam.view;

import com.exam.controller.PledgeController;

import javax.swing.*;
import java.awt.*;

public class StatsView extends JFrame {
    public StatsView(PledgeController pledges){
        super("Summary");
        setSize(360,180); setLocationRelativeTo(null);

        int a = pledges.acceptedCount();
        int r = pledges.rejectedCount();

        var panel = new JPanel(new GridLayout(2,2,8,8));
        panel.add(new JLabel("Accepted: ")); panel.add(new JLabel(String.valueOf(a)));
        panel.add(new JLabel("Rejected: ")); panel.add(new JLabel(String.valueOf(r)));
        setContentPane(panel);
    }
}
