// Main.java
import ui.LoginFrame;
import db.DatabaseManager;
import util.WeatherDataManager;
import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        // 设置系统外观
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());

            // 设置全局字体
            Font font = new Font("微软雅黑", Font.PLAIN, 12);
            UIManager.put("Label.font", font);
            UIManager.put("Button.font", font);
            UIManager.put("TextField.font", font);
            UIManager.put("TextArea.font", font);
            UIManager.put("ComboBox.font", font);
            UIManager.put("Table.font", font);
            UIManager.put("TableHeader.font", new Font("微软雅黑", Font.BOLD, 12));
            UIManager.put("Menu.font", font);
            UIManager.put("MenuItem.font", font);
            UIManager.put("TabbedPane.font", font);

        } catch (Exception e) {
            e.printStackTrace();
        }

        // 启动程序
        SwingUtilities.invokeLater(() -> {
            // 显示启动画面
            showSplashScreen();

            // 初始化数据库连接
            DatabaseManager.getInstance();

            // 启动登录界面
            new LoginFrame().setVisible(true);
        });
    }

    // 显示启动画面
    private static void showSplashScreen() {
        JWindow splash = new JWindow();
        JPanel content = new JPanel(new BorderLayout());
        content.setBackground(Color.WHITE);

        JLabel titleLabel = new JLabel("旅行管理系统", SwingConstants.CENTER);
        titleLabel.setFont(new Font("微软雅黑", Font.BOLD, 24));
        titleLabel.setForeground(new Color(0, 102, 204));

        JLabel loadingLabel = new JLabel("正在加载，请稍候...", SwingConstants.CENTER);
        loadingLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));

        JProgressBar progressBar = new JProgressBar();
        progressBar.setIndeterminate(true);
        progressBar.setPreferredSize(new Dimension(300, 20));

        content.add(titleLabel, BorderLayout.CENTER);
        content.add(loadingLabel, BorderLayout.NORTH);
        content.add(progressBar, BorderLayout.SOUTH);

        splash.setContentPane(content);
        splash.setSize(400, 150);
        splash.setLocationRelativeTo(null);
        splash.setVisible(true);

        // 显示2秒后关闭
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        splash.dispose();
    }
}