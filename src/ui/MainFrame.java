// MainFrame.java
package ui;

import db.DatabaseManager;
import util.WeatherDataManager;
import util.WeatherDataManager.WeatherInfo;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Map;

public class MainFrame extends JFrame {
    private JTabbedPane tabbedPane;
    private JPanel weatherPanel;
    private JPanel attractionsPanel;
    private JPanel tipsPanel;
    private DatabaseManager dbManager;
    private String username;
    private JTable attractionsTable;
    private DefaultTableModel tableModel;
    private JLabel statusLabel;

    public MainFrame(String username) {
        this.username = username;
        this.dbManager = DatabaseManager.getInstance();
        initComponents();
    }

    private void initComponents() {
        setTitle("旅行管理系统 - 欢迎 " + username);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        // 创建菜单栏
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(60, 63, 65));

        // 文件菜单
        JMenu fileMenu = new JMenu("文件");
        fileMenu.setForeground(Color.WHITE);
        fileMenu.setFont(new Font("微软雅黑", Font.PLAIN, 14));

        JMenuItem changeUserItem = new JMenuItem("切换用户");
        changeUserItem.addActionListener(e -> logout());

        JMenuItem exitItem = new JMenuItem("退出");
        exitItem.addActionListener(e -> System.exit(0));

        fileMenu.add(changeUserItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);

        // 工具菜单
        JMenu toolMenu = new JMenu("工具");
        toolMenu.setForeground(Color.WHITE);
        toolMenu.setFont(new Font("微软雅黑", Font.PLAIN, 14));

        JMenuItem refreshItem = new JMenuItem("刷新数据");
        refreshItem.addActionListener(e -> refreshAllData());

        JMenuItem backupItem = new JMenuItem("数据备份");
        backupItem.addActionListener(e -> backupData());

        toolMenu.add(refreshItem);
        toolMenu.add(backupItem);

        // 帮助菜单
        JMenu helpMenu = new JMenu("帮助");
        helpMenu.setForeground(Color.WHITE);
        helpMenu.setFont(new Font("微软雅黑", Font.PLAIN, 14));

        JMenuItem aboutItem = new JMenuItem("关于");
        aboutItem.addActionListener(e -> showAboutDialog());

        JMenuItem helpItem = new JMenuItem("使用帮助");
        helpItem.addActionListener(e -> showHelpDialog());

        helpMenu.add(helpItem);
        helpMenu.addSeparator();
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(toolMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);

        // 创建选项卡面板
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        tabbedPane.setBackground(new Color(240, 248, 255));

        // 天气面板
        weatherPanel = createWeatherPanel();
        tabbedPane.addTab("天气查询", weatherPanel);

        // 景点面板
        attractionsPanel = createAttractionsPanel();
        tabbedPane.addTab("著名景点", attractionsPanel);

        // 出行建议面板
        tipsPanel = createTipsPanel();
        tabbedPane.addTab("出行建议", tipsPanel);

        add(tabbedPane, BorderLayout.CENTER);

        // 状态栏
        statusLabel = new JLabel(" 就绪 | 当前用户：" + username + " | " + getCurrentDateTime());
        statusLabel.setFont(new Font("微软雅黑", Font.PLAIN, 12));
        statusLabel.setBackground(new Color(240, 240, 240));
        statusLabel.setOpaque(true);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(3, 10, 3, 10));
        add(statusLabel, BorderLayout.SOUTH);

        // 启动定时刷新状态栏
        startStatusBarTimer();
    }

    private JPanel createWeatherPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.setBackground(new Color(240, 248, 255));

        // 创建工具栏
        JPanel toolPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        toolPanel.setBackground(new Color(230, 240, 250));
        toolPanel.setBorder(BorderFactory.createTitledBorder("天气查询"));

        JLabel cityLabel = new JLabel("选择城市：");
        cityLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        toolPanel.add(cityLabel);

        // 城市下拉框
        JComboBox<String> cityComboBox = new JComboBox<>();
        cityComboBox.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        cityComboBox.setPreferredSize(new Dimension(150, 30));
        loadCitiesToComboBox(cityComboBox);
        toolPanel.add(cityComboBox);

        toolPanel.add(Box.createHorizontalStrut(20));

        // 查询按钮
        JButton queryButton = new JButton("查询天气");
        queryButton.setFont(new Font("微软雅黑", Font.BOLD, 14));
        queryButton.setBackground(new Color(0, 153, 204));
        queryButton.setForeground(Color.BLACK);
        queryButton.setPreferredSize(new Dimension(120, 35));
        toolPanel.add(queryButton);

        toolPanel.add(Box.createHorizontalStrut(20));

        // 管理按钮
        JButton manageButton = new JButton("管理天气");
        manageButton.setFont(new Font("微软雅黑", Font.BOLD, 14));
        manageButton.setBackground(new Color(255, 153, 0));
        manageButton.setForeground(Color.BLACK);
        manageButton.setPreferredSize(new Dimension(120, 35));
        manageButton.addActionListener(e -> showWeatherManageDialog());
        toolPanel.add(manageButton);

        // 结果显示面板
        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("微软雅黑", Font.PLAIN, 16));
        resultArea.setBackground(Color.WHITE);
        resultArea.setMargin(new Insets(15, 15, 15, 15));
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBorder(BorderFactory.createTitledBorder("天气信息"));
        scrollPane.setPreferredSize(new Dimension(400, 300));

        // 查询按钮事件
        queryButton.addActionListener(e -> {
            String city = (String) cityComboBox.getSelectedItem();
            if (city != null && !city.isEmpty()) {
                queryWeatherFromDB(city, resultArea);
                statusLabel.setText(" 已查询 " + city + " 的天气信息 | " + getCurrentDateTime());
            } else {
                JOptionPane.showMessageDialog(this, "请选择城市！");
            }
        });

        // 默认查询第一个城市
        SwingUtilities.invokeLater(() -> {
            if (cityComboBox.getItemCount() > 0) {
                String defaultCity = (String) cityComboBox.getItemAt(0);
                queryWeatherFromDB(defaultCity, resultArea);
            }
        });

        panel.add(toolPanel, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel createAttractionsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.setBackground(new Color(240, 248, 255));

        // 搜索面板
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        searchPanel.setBackground(new Color(230, 240, 250));
        searchPanel.setBorder(BorderFactory.createTitledBorder("景点搜索"));

        searchPanel.add(new JLabel("按城市搜索："));
        JTextField searchField = new JTextField(15);
        searchField.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        searchPanel.add(searchField);

        JButton searchButton = new JButton("搜索");
        searchButton.setFont(new Font("微软雅黑", Font.BOLD, 14));
        searchButton.setBackground(new Color(0, 153, 204));
        searchButton.setForeground(Color.BLACK);
        searchButton.setPreferredSize(new Dimension(90, 30));
        searchPanel.add(searchButton);

        JButton refreshButton = new JButton("刷新");
        refreshButton.setFont(new Font("微软雅黑", Font.BOLD, 14));
        refreshButton.setBackground(new Color(102, 102, 102));
        refreshButton.setForeground(Color.BLACK);
        refreshButton.setPreferredSize(new Dimension(90, 30));
        refreshButton.addActionListener(e -> {
            loadAttractionsData();
            searchField.setText("");
        });
        searchPanel.add(refreshButton);

        // 表格
        String[] columns = {"ID", "景点名称", "城市", "最佳季节", "门票价格", "评分"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                if (columnIndex == 5) return Double.class;
                return String.class;
            }
        };

        attractionsTable = new JTable(tableModel);
        attractionsTable.setFont(new Font("微软雅黑", Font.PLAIN, 13));
        attractionsTable.setRowHeight(28);
        attractionsTable.getTableHeader().setFont(new Font("微软雅黑", Font.BOLD, 13));
        attractionsTable.getTableHeader().setBackground(new Color(200, 200, 200));
        attractionsTable.setSelectionBackground(new Color(184, 207, 229));

        JScrollPane scrollPane = new JScrollPane(attractionsTable);
        scrollPane.setPreferredSize(new Dimension(800, 300));

        // 详细信息显示区
        JTextArea detailArea = new JTextArea();
        detailArea.setEditable(false);
        detailArea.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        detailArea.setBackground(new Color(250, 250, 250));
        detailArea.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane detailScroll = new JScrollPane(detailArea);
        detailScroll.setPreferredSize(new Dimension(0, 150));
        detailScroll.setBorder(BorderFactory.createTitledBorder("景点详情"));

        // 表格选择事件
        attractionsTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = attractionsTable.getSelectedRow();
                if (selectedRow >= 0) {
                    int id = (int) tableModel.getValueAt(selectedRow, 0);
                    loadAttractionDetail(id, detailArea);
                }
            }
        });

        searchButton.addActionListener(e -> {
            String city = searchField.getText().trim();
            if (city.isEmpty()) {
                loadAttractionsData();
            } else {
                searchAttractionsByCity(city);
            }
        });

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT, scrollPane, detailScroll);
        splitPane.setDividerLocation(350);
        splitPane.setResizeWeight(0.7);

        panel.add(searchPanel, BorderLayout.NORTH);
        panel.add(splitPane, BorderLayout.CENTER);

        // 加载数据
        loadAttractionsData();

        return panel;
    }

    private JPanel createTipsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.setBackground(new Color(240, 248, 255));

        // 创建分类面板
        JPanel categoryPanel = new JPanel(new BorderLayout());
        categoryPanel.setBackground(new Color(230, 240, 250));
        categoryPanel.setBorder(BorderFactory.createTitledBorder("建议分类"));

        DefaultListModel<String> listModel = new DefaultListModel<>();
        JList<String> tipsList = new JList<>(listModel);
        tipsList.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        tipsList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tipsList.setBackground(Color.WHITE);

        JScrollPane listScroll = new JScrollPane(tipsList);
        listScroll.setPreferredSize(new Dimension(220, 0));
        categoryPanel.add(listScroll, BorderLayout.CENTER);

        // 内容显示区
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(new Color(230, 240, 250));
        contentPanel.setBorder(BorderFactory.createTitledBorder("详细内容"));

        JTextArea contentArea = new JTextArea();
        contentArea.setEditable(false);
        contentArea.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        contentArea.setLineWrap(true);
        contentArea.setWrapStyleWord(true);
        contentArea.setBackground(Color.WHITE);
        contentArea.setMargin(new Insets(10, 10, 10, 10));

        JScrollPane contentScroll = new JScrollPane(contentArea);
        contentPanel.add(contentScroll, BorderLayout.CENTER);

        // 加载出行建议数据
        List<Map<String, Object>> tips = dbManager.getTravelTips();
        for (Map<String, Object> tip : tips) {
            listModel.addElement(tip.get("title") + " (" + tip.get("category") + ")");
        }

        // 列表选择事件
        tipsList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int index = tipsList.getSelectedIndex();
                if (index >= 0 && index < tips.size()) {
                    Map<String, Object> tip = tips.get(index);
                    contentArea.setText(tip.get("content").toString());
                }
            }
        });

        // 默认选择第一个
        if (tips.size() > 0) {
            tipsList.setSelectedIndex(0);
        }

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, categoryPanel, contentPanel);
        splitPane.setDividerLocation(250);
        splitPane.setResizeWeight(0.3);

        panel.add(splitPane, BorderLayout.CENTER);

        return panel;
    }

    // 加载城市到下拉框
    private void loadCitiesToComboBox(JComboBox<String> cityComboBox) {
        List<String> cities = dbManager.getAllCities();
        for (String city : cities) {
            cityComboBox.addItem(city);
        }
    }

    // 从数据库查询天气
    private void queryWeatherFromDB(String city, JTextArea resultArea) {
        WeatherInfo weather = dbManager.getWeatherByCity(city);
        resultArea.setText(weather.toString());
    }

    // 显示天气管理对话框
    private void showWeatherManageDialog() {
        JDialog dialog = new JDialog(this, "天气数据管理", true);
        dialog.setSize(550, 500);
        dialog.setLocationRelativeTo(this);
        dialog.setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // 城市选择面板
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setBorder(BorderFactory.createTitledBorder("选择城市"));

        topPanel.add(new JLabel("城市："));
        JComboBox<String> cityCombo = new JComboBox<>();
        loadCitiesToComboBox(cityCombo);
        cityCombo.setPreferredSize(new Dimension(150, 30));
        topPanel.add(cityCombo);

        JButton loadButton = new JButton("加载数据");
        loadButton.setBackground(new Color(0, 153, 204));
        loadButton.setForeground(Color.WHITE);
        topPanel.add(loadButton);

        // 编辑面板
        JPanel editPanel = new JPanel(new GridBagLayout());
        editPanel.setBorder(BorderFactory.createTitledBorder("编辑天气数据"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 温度
        gbc.gridx = 0; gbc.gridy = 0;
        JLabel tempLabel = new JLabel("温度：");
        tempLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        editPanel.add(tempLabel, gbc);

        JTextField tempField = new JTextField(15);
        tempField.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        gbc.gridx = 1;
        editPanel.add(tempField, gbc);

        // 天气状况
        gbc.gridx = 0; gbc.gridy = 1;
        JLabel weatherLabel = new JLabel("天气状况：");
        weatherLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        editPanel.add(weatherLabel, gbc);

        JTextField weatherField = new JTextField(15);
        weatherField.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        gbc.gridx = 1;
        editPanel.add(weatherField, gbc);

        // 风向
        gbc.gridx = 0; gbc.gridy = 2;
        JLabel windDirLabel = new JLabel("风向：");
        windDirLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        editPanel.add(windDirLabel, gbc);

        JTextField windDirField = new JTextField(15);
        windDirField.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        gbc.gridx = 1;
        editPanel.add(windDirField, gbc);

        // 风速
        gbc.gridx = 0; gbc.gridy = 3;
        JLabel windSpeedLabel = new JLabel("风速：");
        windSpeedLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        editPanel.add(windSpeedLabel, gbc);

        JTextField windSpeedField = new JTextField(15);
        windSpeedField.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        gbc.gridx = 1;
        editPanel.add(windSpeedField, gbc);

        // 湿度
        gbc.gridx = 0; gbc.gridy = 4;
        JLabel humidityLabel = new JLabel("湿度：");
        humidityLabel.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        editPanel.add(humidityLabel, gbc);

        JTextField humidityField = new JTextField(15);
        humidityField.setFont(new Font("微软雅黑", Font.PLAIN, 14));
        gbc.gridx = 1;
        editPanel.add(humidityField, gbc);

        // 按钮面板
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));

        JButton saveButton = new JButton("保存修改");
        saveButton.setFont(new Font("微软雅黑", Font.BOLD, 14));
        saveButton.setBackground(new Color(0, 153, 76));
        saveButton.setForeground(Color.WHITE);
        saveButton.setPreferredSize(new Dimension(120, 35));

        JButton generateButton = new JButton("生成模拟数据");
        generateButton.setFont(new Font("微软雅黑", Font.BOLD, 14));
        generateButton.setBackground(new Color(255, 153, 0));
        generateButton.setForeground(Color.WHITE);
        generateButton.setPreferredSize(new Dimension(140, 35));

        JButton cancelButton = new JButton("取消");
        cancelButton.setFont(new Font("微软雅黑", Font.BOLD, 14));
        cancelButton.setBackground(new Color(153, 153, 153));
        cancelButton.setForeground(Color.WHITE);
        cancelButton.setPreferredSize(new Dimension(100, 35));

        buttonPanel.add(saveButton);
        buttonPanel.add(generateButton);
        buttonPanel.add(cancelButton);

        // 加载按钮事件
        loadButton.addActionListener(e -> {
            String city = (String) cityCombo.getSelectedItem();
            if (city != null) {
                WeatherInfo weather = dbManager.getWeatherByCity(city);
                tempField.setText(weather.getTemperature());
                weatherField.setText(weather.getWeather());
                windDirField.setText(weather.getWindDirection());
                windSpeedField.setText(weather.getWindSpeed());
                humidityField.setText(weather.getHumidity());
            }
        });

        // 生成模拟数据按钮事件
        generateButton.addActionListener(e -> {
            String city = (String) cityCombo.getSelectedItem();
            if (city != null) {
                WeatherInfo mockWeather = WeatherDataManager.generateMockWeatherData(city);
                tempField.setText(mockWeather.getTemperature());
                weatherField.setText(mockWeather.getWeather());
                windDirField.setText(mockWeather.getWindDirection());
                windSpeedField.setText(mockWeather.getWindSpeed());
                humidityField.setText(mockWeather.getHumidity());
            }
        });

        // 保存按钮事件
        saveButton.addActionListener(e -> {
            String city = (String) cityCombo.getSelectedItem();
            if (city != null) {
                WeatherInfo weather = new WeatherInfo();
                weather.setCity(city);
                weather.setTemperature(tempField.getText());
                weather.setWeather(weatherField.getText());
                weather.setWindDirection(windDirField.getText());
                weather.setWindSpeed(windSpeedField.getText());
                weather.setHumidity(humidityField.getText());
                weather.setUpdateTime("手动更新");

                if (dbManager.updateWeatherData(city, weather)) {
                    JOptionPane.showMessageDialog(dialog, "天气数据更新成功！");
                    dialog.dispose();
                    // 刷新主界面的天气显示
                    refreshWeatherDisplay();
                    statusLabel.setText(" 天气数据已更新 | " + getCurrentDateTime());
                } else {
                    JOptionPane.showMessageDialog(dialog, "更新失败！", "错误", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // 取消按钮事件
        cancelButton.addActionListener(e -> dialog.dispose());

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(editPanel, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        dialog.add(mainPanel);
        dialog.setVisible(true);
    }

    // 刷新天气显示
    private void refreshWeatherDisplay() {
        int selectedIndex = tabbedPane.getSelectedIndex();
        weatherPanel = createWeatherPanel();
        tabbedPane.setComponentAt(0, weatherPanel);
        if (selectedIndex == 0) {
            tabbedPane.setSelectedIndex(0);
        }
    }

    // 加载景点数据
    private void loadAttractionsData() {
        tableModel.setRowCount(0);
        List<Map<String, Object>> list = dbManager.getAllAttractions();
        for (Map<String, Object> map : list) {
            tableModel.addRow(new Object[]{
                    map.get("id"),
                    map.get("name"),
                    map.get("city"),
                    map.get("best_season"),
                    String.format("¥%.2f", map.get("ticket_price")),
                    map.get("rating")
            });
        }
    }

    // 按城市搜索景点
    private void searchAttractionsByCity(String city) {
        tableModel.setRowCount(0);
        List<Map<String, Object>> list = dbManager.searchAttractionsByCity(city);
        for (Map<String, Object> map : list) {
            tableModel.addRow(new Object[]{
                    map.get("id"),
                    map.get("name"),
                    map.get("city"),
                    map.get("best_season"),
                    String.format("¥%.2f", map.get("ticket_price")),
                    map.get("rating")
            });
        }

        if (list.isEmpty()) {
            JOptionPane.showMessageDialog(this, "未找到" + city + "的景点信息！");
        }
    }

    // 加载景点详情
    private void loadAttractionDetail(int id, JTextArea detailArea) {
        List<Map<String, Object>> list = dbManager.getAllAttractions();
        for (Map<String, Object> map : list) {
            if ((int) map.get("id") == id) {
                StringBuilder sb = new StringBuilder();
                sb.append("═══════════════════════════════\n");
                sb.append("        景点详细信息\n");
                sb.append("═══════════════════════════════\n");
                sb.append("🏯 景点名称：").append(map.get("name")).append("\n");
                sb.append("📍 所在城市：").append(map.get("city")).append("\n");
                sb.append("📅 最佳季节：").append(map.get("best_season")).append("\n");
                sb.append("💰 门票价格：¥").append(map.get("ticket_price")).append("\n");
                sb.append("⭐ 评分：").append(map.get("rating")).append("分\n");
                sb.append("───────────────────────────\n");
                sb.append("📝 详细描述：\n").append(map.get("description")).append("\n");
                sb.append("═══════════════════════════════");
                detailArea.setText(sb.toString());
                break;
            }
        }
    }

    // 刷新所有数据
    private void refreshAllData() {
        loadAttractionsData();
        refreshWeatherDisplay();
        statusLabel.setText(" 数据已刷新 | " + getCurrentDateTime());
    }

    // 数据备份
    private void backupData() {
        JOptionPane.showMessageDialog(this,
                "数据备份功能开发中...\n当前天气数据条数：" + dbManager.getAllWeatherData().size() +
                        "\n景点数据条数：" + dbManager.getAllAttractions().size(),
                "数据备份",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // 退出登录
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "确定要切换用户吗？",
                "切换用户",
                JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            new LoginFrame().setVisible(true);
            dispose();
        }
    }

    // 显示关于对话框
    private void showAboutDialog() {
        String aboutText =
                "旅行管理系统 v2.0\n\n" +
                        "© 2024 旅行管理团队\n\n" +
                        "功能特点：\n" +
                        "• 天气查询与管理\n" +
                        "• 著名景点浏览\n" +
                        "• 出行建议指南\n" +
                        "• 数据库存储数据\n\n" +
                        "联系方式：\n" +
                        "邮箱：support@travel.com\n" +
                        "电话：400-123-4567";

        JOptionPane.showMessageDialog(this, aboutText, "关于", JOptionPane.INFORMATION_MESSAGE);
    }

    // 显示帮助对话框
    private void showHelpDialog() {
        String helpText =
                "使用帮助\n\n" +
                        "1. 天气查询：选择城市点击查询按钮查看天气\n" +
                        "2. 管理天气：点击管理按钮可以修改天气数据\n" +
                        "3. 景点浏览：点击景点可查看详细信息\n" +
                        "4. 景点搜索：输入城市名搜索当地景点\n" +
                        "5. 出行建议：点击左侧列表查看详细建议\n\n" +
                        "如有问题请联系客服。";

        JOptionPane.showMessageDialog(this, helpText, "使用帮助", JOptionPane.INFORMATION_MESSAGE);
    }

    // 获取当前日期时间
    private String getCurrentDateTime() {
        return new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new java.util.Date());
    }

    // 启动状态栏定时刷新
    private void startStatusBarTimer() {
        new Timer(1000, e -> {
            statusLabel.setText(" 就绪 | 当前用户：" + username + " | " + getCurrentDateTime());
        }).start();
    }
}