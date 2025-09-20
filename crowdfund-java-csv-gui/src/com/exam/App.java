package com.exam;

import com.exam.csv.*;
import com.exam.controller.*;
import com.exam.model.User;
import com.exam.view.*;

import javax.swing.*;

public class App {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            String dataDir = "data";
            FileDb db = new FileDb(dataDir);
            db.ensureDir();

            UserRepo userRepo = new UserRepo(db);
            ProjectRepo projectRepo = new ProjectRepo(db);
            RewardRepo rewardRepo = new RewardRepo(db);
            PledgeRepo pledgeRepo = new PledgeRepo(db);

            AuthController auth = new AuthController(userRepo);
            ProjectController projects = new ProjectController(projectRepo, rewardRepo);
            PledgeController pledges = new PledgeController(pledgeRepo, projectRepo, rewardRepo);

            LoginView login = new LoginView(auth);
            login.setOnSuccess((User u) -> {
                ProjectListView list = new ProjectListView(projects, pledges, u);
                list.setVisible(true);
            });
            login.setVisible(true);
        });
    }

}
