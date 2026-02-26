// LoginFrame.java
package ui;

import db.DatabaseManager;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private JTextField usernameField;
    private JPasswordField passwordField;
    private DatabaseManager dbManager;
    private JPanel cardPanel;
    private CardLayout cardLayout;

    public LoginFrame() {
        dbManager = DatabaseManager.getInstance();
        initComponents();
    }

    private void initComponents() {
        setTitle("旅行管理系统 - 登录/注册");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 350);
        setLocationRelativeTo(null);
        setResizable(false);

        // 设置图标（如果有的话）
        // setIconImage(Toolkit.getDefaultToolkit().getImage("icon.png"));

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // 登录面板
        JPanel loginPanel = createLoginPanel();
        // 注册面板
        JPanel registerPanel = createRegisterPanel();

        cardPanel.add(loginPanel, "login");
        cardPanel.add(registerPanel, "register");

        add(cardPanel);

        // 显示登录面板
        cardLayout.show(cardPanel, "login");
    }

    private JPanel createLoginPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 248, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);

        // 标题
        JLabel titleLabel = new JLabel("旅行管理系统");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 102, 204));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        // 副标题
        JLabel subtitleLabel = new JLabel("用户登录");
        subtitleLabel.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        subtitleLabel.setForeground(new Color(102, 102, 102));
        gbc.gridy = 1;
        panel.add(subtitleLabel, gbc);

        // 用户名
        gbc.gridwidth = 1;
        gbc.gridy = 2;
        gbc.gridx = 0;
        JLabel userLabel = new JLabel("用户名：");
        userLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        panel.add(userLabel, gbc);

        usernameField = new JTextField(15);
        usernameField.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        gbc.gridx = 1;
        panel.add(usernameField, gbc);

        // 密码
        gbc.gridy = 3;
        gbc.gridx = 0;
        JLabel passLabel = new JLabel("密码：");
        passLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        panel.add(passLabel, gbc);

        passwordField = new JPasswordField(15);
        passwordField.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        gbc.gridx = 1;
        panel.add(passwordField, gbc);

        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setOpaque(false);

        JButton loginButton = new JButton("登录");
        loginButton.setFont(new Font("微软雅黑", Font.BOLD, 14));
        loginButton.setBackground(new Color(0, 153, 76));
        loginButton.setForeground(Color.BLACK);
        loginButton.setPreferredSize(new Dimension(100, 35));
        loginButton.addActionListener(e -> login());

        JButton registerButton = new JButton("注册账号");
        registerButton.setFont(new Font("微软雅黑", Font.BOLD, 14));
        registerButton.setBackground(new Color(255, 153, 0));
        registerButton.setForeground(Color.BLACK);
        registerButton.setPreferredSize(new Dimension(100, 35));
        registerButton.addActionListener(e -> cardLayout.show(cardPanel, "register"));

        buttonPanel.add(loginButton);
        buttonPanel.add(registerButton);

        gbc.gridy = 4;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);

        return panel;
    }

    private JPanel createRegisterPanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(240, 248, 255));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // 标题
        JLabel titleLabel = new JLabel("旅行管理系统");
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 102, 204));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(titleLabel, gbc);

        // 副标题
        JLabel subtitleLabel = new JLabel("用户注册");
        subtitleLabel.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        subtitleLabel.setForeground(new Color(102, 102, 102));
        gbc.gridy = 1;
        panel.add(subtitleLabel, gbc);

        // 用户名
        gbc.gridwidth = 1;
        gbc.gridy = 2;
        gbc.gridx = 0;
        JLabel userLabel = new JLabel("用户名：");
        userLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        panel.add(userLabel, gbc);

        JTextField regUsernameField = new JTextField(15);
        regUsernameField.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        gbc.gridx = 1;
        panel.add(regUsernameField, gbc);

        // 密码
        gbc.gridy = 3;
        gbc.gridx = 0;
        JLabel passLabel = new JLabel("密码：");
        passLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        panel.add(passLabel, gbc);

        JPasswordField regPasswordField = new JPasswordField(15);
        regPasswordField.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        gbc.gridx = 1;
        panel.add(regPasswordField, gbc);

        // 确认密码
        gbc.gridy = 4;
        gbc.gridx = 0;
        JLabel confirmLabel = new JLabel("确认密码：");
        confirmLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        panel.add(confirmLabel, gbc);

        JPasswordField confirmPasswordField = new JPasswordField(15);
        confirmPasswordField.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        gbc.gridx = 1;
        panel.add(confirmPasswordField, gbc);

        // 邮箱
        gbc.gridy = 5;
        gbc.gridx = 0;
        JLabel emailLabel = new JLabel("邮箱：");
        emailLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        panel.add(emailLabel, gbc);

        JTextField emailField = new JTextField(15);
        emailField.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        gbc.gridx = 1;
        panel.add(emailField, gbc);

        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        buttonPanel.setOpaque(false);

        JButton regButton = new JButton("注册");
        regButton.setFont(new Font("微软雅黑", Font.BOLD, 14));
        regButton.setBackground(new Color(0, 153, 76));
        regButton.setForeground(Color.BLACK);
        regButton.setPreferredSize(new Dimension(100, 35));
        regButton.addActionListener(e -> {
            String username = regUsernameField.getText();
            String password = new String(regPasswordField.getPassword());
            String confirmPassword = new String(confirmPasswordField.getPassword());
            String email = emailField.getText();

            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "用户名和密码不能为空！");
                return;
            }

            if (username.length() < 3) {
                JOptionPane.showMessageDialog(this, "用户名长度不能小于3位！");
                return;
            }

            if (password.length() < 6) {
                JOptionPane.showMessageDialog(this, "密码长度不能小于6位！");
                return;
            }

            if (!password.equals(confirmPassword)) {
                JOptionPane.showMessageDialog(this, "两次输入的密码不一致！");
                return;
            }

            if (!email.contains("@") || !email.contains(".")) {
                JOptionPane.showMessageDialog(this, "请输入有效的邮箱地址！");
                return;
            }

            if (dbManager.register(username, password, email)) {
                JOptionPane.showMessageDialog(this, "注册成功！请登录。");
                regUsernameField.setText("");
                regPasswordField.setText("");
                confirmPasswordField.setText("");
                emailField.setText("");
                cardLayout.show(cardPanel, "login");
            } else {
                JOptionPane.showMessageDialog(this, "注册失败，用户名可能已存在！");
            }
        });

        JButton backButton = new JButton("返回登录");
        backButton.setFont(new Font("微软雅黑", Font.BOLD, 14));
        backButton.setBackground(new Color(255, 153, 0));
        backButton.setForeground(Color.BLACK);
        backButton.setPreferredSize(new Dimension(100, 35));
        backButton.addActionListener(e -> {
            regUsernameField.setText("");
            regPasswordField.setText("");
            confirmPasswordField.setText("");
            emailField.setText("");
            cardLayout.show(cardPanel, "login");
        });

        buttonPanel.add(regButton);
        buttonPanel.add(backButton);

        gbc.gridy = 6;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(buttonPanel, gbc);

        return panel;
    }

    private void login() {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "请输入用户名和密码！");
            return;
        }

        if (dbManager.login(username, password)) {
            JOptionPane.showMessageDialog(this, "登录成功！欢迎 " + username);
            new MainFrame(username).setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "用户名或密码错误！");
            usernameField.setText("");
            passwordField.setText("");
            usernameField.requestFocus();
        }
    }
}