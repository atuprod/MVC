package com.exam.view;

import com.exam.controller.ProjectController;
import com.exam.controller.PledgeController;
import com.exam.model.Project;
import com.exam.model.RewardTier;
import com.exam.model.User;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class ProjectDetailView extends JDialog {   // ใช้ JDialog เพื่อให้มี owner ได้
    private final ProjectController projects;
    private final PledgeController pledges;
    private final User user;
    private final int projectId;

    private JLabel lbProgress, lbDeadline, lbName;
    private JComboBox<RewardTier> cbRewards;
    private JTextField tfAmount;
    private JTextArea notes;

    // ✅ constructor ใหม่ ที่รับ ProjectListView owner
    public ProjectDetailView(ProjectListView owner, ProjectController projects, PledgeController pledges, User user, int projectId){
        super(owner, "Project Detail", true); // modal dialog
        this.projects = projects;
        this.pledges = pledges;
        this.user = user;
        this.projectId = projectId;
        setSize(640,500);
        setLocationRelativeTo(owner);
        build();
        load();
    }

    private void build(){
        var panel = new JPanel(new BorderLayout());
        var info = new JPanel();
        info.setLayout(new BoxLayout(info, BoxLayout.Y_AXIS));

        lbName = new JLabel(" "); lbName.setFont(lbName.getFont().deriveFont(Font.BOLD, 18f));
        lbProgress = new JLabel(" ");
        lbDeadline = new JLabel(" ");
        info.add(lbName); info.add(lbProgress); info.add(lbDeadline);

        var pledgePane = new JPanel(new FlowLayout(FlowLayout.LEFT));
        tfAmount = new JTextField(8);
        cbRewards = new JComboBox<>();
        cbRewards.addItem(null);
        var btn = new JButton("Pledge");
        pledgePane.add(new JLabel("Amount:")); pledgePane.add(tfAmount);
        pledgePane.add(new JLabel("Reward:")); pledgePane.add(cbRewards);
        pledgePane.add(btn);

        notes = new JTextArea(6, 50);
        notes.setEditable(false);
        var panel2 = new JPanel(new BorderLayout());
        panel2.add(new JLabel("Notes"), BorderLayout.NORTH);
        panel2.add(new JScrollPane(notes), BorderLayout.CENTER);

        panel.add(info, BorderLayout.NORTH);
        panel.add(pledgePane, BorderLayout.CENTER);
        panel.add(panel2, BorderLayout.SOUTH);
        setContentPane(panel);

        btn.addActionListener(e -> {
            RewardTier r = (RewardTier) cbRewards.getSelectedItem();
            Integer rewardId = r==null? null : r.id;
            int amount;
            try { amount = Integer.parseInt(tfAmount.getText().trim()); }
            catch (Exception ex){ JOptionPane.showMessageDialog(this, "Invalid amount"); return; }
            String result = pledges.createPledge(user.id, projectId, amount, rewardId);
            JOptionPane.showMessageDialog(this, result);

            // ปิดหน้าต่างและรีโหลด ProjectListView
            if (getOwner() instanceof ProjectListView plv) {
                plv.reloadProjects();
            }
            dispose();
        });
    }

    private void load(){
        Project p = projects.find(projectId);
        if (p==null){ dispose(); return; }
        setTitle(p.name);
        lbName.setText(p.name + " — " + p.category);
        lbProgress.setText("Progress: " + p.currentAmount + " / " + p.goalAmount + " (" + p.progressPercent() + "%)");
        lbDeadline.setText("Deadline: " + p.deadline);

        cbRewards.removeAllItems();
        cbRewards.addItem(null);
        List<RewardTier> rewards = projects.rewardTiers(projectId);
        for (RewardTier r : rewards) cbRewards.addItem(r);

        notes.setText("• Support at least min amount of selected reward (if any)\n" +
                "• Project must be open (deadline in future)\n" +
                "• Successful pledge updates current amount and decreases reward quota");
    }
}
