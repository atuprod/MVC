package com.exam.view;

import com.exam.controller.AuthController;
import com.exam.model.User;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class LoginView extends JFrame {
    private final AuthController auth;
    private Consumer<User> onSuccess;

    public LoginView(AuthController auth){
        super("Login");
        this.auth = auth;
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(360,200);
        setLocationRelativeTo(null);
        build();
    }

    public void setOnSuccess(Consumer<User> onSuccess){
        this.onSuccess = onSuccess;
    }

    private void build(){
        var panel = new JPanel(new GridBagLayout());
        var c = new GridBagConstraints();
        c.insets = new Insets(6,6,6,6);

        var tfUser = new JTextField("user1", 16);
        var tfPass = new JPasswordField("1234", 16);
        var status = new JLabel(" ");

        c.gridx=0;c.gridy=0; panel.add(new JLabel("Username:"), c);
        c.gridx=1; panel.add(tfUser, c);
        c.gridx=0;c.gridy=1; panel.add(new JLabel("Password:"), c);
        c.gridx=1; panel.add(tfPass, c);
        var btn = new JButton("Login");
        c.gridx=0;c.gridy=2;c.gridwidth=2; panel.add(btn, c);
        c.gridy=3; panel.add(status, c);
        setContentPane(panel);

        btn.addActionListener(e -> {
            var u = auth.login(tfUser.getText().trim(), new String(tfPass.getPassword()));
            if (u==null){ status.setText("Invalid credentials"); return; }
            dispose();
            if (onSuccess!=null) onSuccess.accept(u);
        });
    }
}
