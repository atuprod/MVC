package com.exam.view;

import com.exam.controller.ProjectController;
import com.exam.controller.PledgeController;
import com.exam.model.Project;
import com.exam.model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ProjectListView extends JFrame {
    private final ProjectController projects;
    private final PledgeController pledges;
    private final User user;
    private JComboBox<String> cbCategory, cbSort;
    private JTextField tfQ;
    private JTable table;
    private DefaultTableModel model;

    public ProjectListView(ProjectController projects, PledgeController pledges, User user){
        super("Projects — Logged in as " + user.username);
        this.projects=projects;
        this.pledges=pledges;
        this.user=user;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(860,520);
        setLocationRelativeTo(null);
        build();
        reload();
    }

    private void build(){
        var north = new JPanel(new FlowLayout(FlowLayout.LEFT));
        tfQ = new JTextField(18);
        cbCategory = new JComboBox<>();
        cbCategory.addItem("All");
        for (var c : projects.categories()) cbCategory.addItem(c);
        cbSort = new JComboBox<>(new String[]{"new","deadline","top"});
        var btn = new JButton("Apply");
        var stats = new JButton("Stats");

        north.add(new JLabel("Search:")); north.add(tfQ);
        north.add(new JLabel("Category:")); north.add(cbCategory);
        north.add(new JLabel("Sort:")); north.add(cbSort);
        north.add(btn); north.add(stats);

        model = new DefaultTableModel(new String[]{"ID","Name","Category","Goal","Current","Deadline","%"}, 0){
            @Override public boolean isCellEditable(int r,int c){ return false; }
        };
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        var south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        var open = new JButton("Open");
        south.add(open);

        btn.addActionListener(e -> reload());
        stats.addActionListener(e -> new StatsView(pledges).setVisible(true));
        open.addActionListener(e -> openSelected());

        setLayout(new BorderLayout());
        add(north, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(south, BorderLayout.SOUTH);
    }

    private void reload(){
        String q = tfQ.getText().trim();
        String cat = (String)cbCategory.getSelectedItem();
        String sort = (String)cbSort.getSelectedItem();
        List<Project> list = projects.list(q, cat, sort);
        model.setRowCount(0);
        for (Project p : list){
            model.addRow(new Object[]{p.id, p.name, p.category, p.goalAmount, p.currentAmount, p.deadline, p.progressPercent()});
        }
    }

    public void reloadProjects(){
        reload();
    }


    private void openSelected(){
        int r = table.getSelectedRow();
        if (r<0){ JOptionPane.showMessageDialog(this,"Select a project"); return; }
        int id = (int) model.getValueAt(r,0);
        new ProjectDetailView(this, projects, pledges, user, id).setVisible(true);

    }
}
