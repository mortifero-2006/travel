// DatabaseManager.java
package db;

import util.WeatherDataManager.WeatherInfo;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DatabaseManager {
    private static final String URL = "jdbc:mysql://localhost:3306/travel_system?useSSL=false&serverTimezone=UTC&characterEncoding=utf8";
    private static final String USER = "root";
    private static final String PASSWORD = "12345"; // 请修改为您的数据库密码

    private static DatabaseManager instance;
    private Connection connection;

    private DatabaseManager() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("数据库连接成功！");
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("数据库连接失败！");
        }
    }

    public static DatabaseManager getInstance() {
        if (instance == null) {
            synchronized (DatabaseManager.class) {
                if (instance == null) {
                    instance = new DatabaseManager();
                }
            }
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }

    // 用户登录验证
    public boolean login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            ResultSet rs = pstmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 用户注册
    public boolean register(String username, String password, String email) {
        String sql = "INSERT INTO users (username, password, email) VALUES (?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, username);
            pstmt.setString(2, password);
            pstmt.setString(3, email);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 获取所有景点
    public List<Map<String, Object>> getAllAttractions() {
        List<Map<String, Object>> list = new ArrayList<>();
        String sql = "SELECT * FROM attractions ORDER BY rating DESC";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("id", rs.getInt("id"));
                map.put("name", rs.getString("name"));
                map.put("city", rs.getString("city"));
                map.put("description", rs.getString("description"));
                map.put("best_season", rs.getString("best_season"));
                map.put("ticket_price", rs.getDouble("ticket_price"));
                map.put("rating", rs.getDouble("rating"));
                list.add(map);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // 根据城市搜索景点
    public List<Map<String, Object>> searchAttractionsByCity(String city) {
        List<Map<String, Object>> list = new ArrayList<>();
        String sql = "SELECT * FROM attractions WHERE city LIKE ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, "%" + city + "%");
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("id", rs.getInt("id"));
                map.put("name", rs.getString("name"));
                map.put("city", rs.getString("city"));
                map.put("description", rs.getString("description"));
                map.put("best_season", rs.getString("best_season"));
                map.put("ticket_price", rs.getDouble("ticket_price"));
                map.put("rating", rs.getDouble("rating"));
                list.add(map);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // 获取出行建议
    public List<Map<String, Object>> getTravelTips() {
        List<Map<String, Object>> list = new ArrayList<>();
        String sql = "SELECT * FROM travel_tips ORDER BY category";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("id", rs.getInt("id"));
                map.put("category", rs.getString("category"));
                map.put("title", rs.getString("title"));
                map.put("content", rs.getString("content"));
                list.add(map);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // ==================== 天气相关方法 ====================

    // 获取城市天气
    public WeatherInfo getWeatherByCity(String city) {
        WeatherInfo weather = new WeatherInfo();
        String sql = "SELECT * FROM weather_data WHERE city = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, city);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                weather.setCity(rs.getString("city"));
                weather.setTemperature(rs.getString("temperature"));
                weather.setWeather(rs.getString("weather_condition"));
                weather.setWindDirection(rs.getString("wind_direction"));
                weather.setWindSpeed(rs.getString("wind_speed"));
                weather.setHumidity(rs.getString("humidity"));
                weather.setUpdateTime(rs.getString("update_time"));
            } else {
                weather.setCity(city);
                weather.setTemperature("暂无数据");
                weather.setWeather("暂无数据");
                weather.setWindDirection("暂无数据");
                weather.setWindSpeed("暂无数据");
                weather.setHumidity("暂无数据");
                weather.setUpdateTime("暂无数据");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return weather;
    }

    // 获取所有城市的天气数据
    public List<WeatherInfo> getAllWeatherData() {
        List<WeatherInfo> list = new ArrayList<>();
        String sql = "SELECT * FROM weather_data ORDER BY city";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                WeatherInfo weather = new WeatherInfo();
                weather.setCity(rs.getString("city"));
                weather.setTemperature(rs.getString("temperature"));
                weather.setWeather(rs.getString("weather_condition"));
                weather.setWindDirection(rs.getString("wind_direction"));
                weather.setWindSpeed(rs.getString("wind_speed"));
                weather.setHumidity(rs.getString("humidity"));
                weather.setUpdateTime(rs.getString("update_time"));
                list.add(weather);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // 更新天气数据
    public boolean updateWeatherData(String city, WeatherInfo weather) {
        String sql = "INSERT INTO weather_data (city, temperature, weather_condition, wind_direction, wind_speed, humidity) " +
                "VALUES (?, ?, ?, ?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE " +
                "temperature = VALUES(temperature), " +
                "weather_condition = VALUES(weather_condition), " +
                "wind_direction = VALUES(wind_direction), " +
                "wind_speed = VALUES(wind_speed), " +
                "humidity = VALUES(humidity)";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, city);
            pstmt.setString(2, weather.getTemperature());
            pstmt.setString(3, weather.getWeather());
            pstmt.setString(4, weather.getWindDirection());
            pstmt.setString(5, weather.getWindSpeed());
            pstmt.setString(6, weather.getHumidity());

            int result = pstmt.executeUpdate();

            // 记录更新日志
            if (result > 0) {
                logWeatherUpdate(city);
            }

            return result > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 记录天气更新日志
    private void logWeatherUpdate(String city) {
        String sql = "INSERT INTO weather_update_log (city) VALUES (?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, city);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // 获取城市列表
    public List<String> getAllCities() {
        List<String> cities = new ArrayList<>();
        String sql = "SELECT DISTINCT city FROM weather_data ORDER BY city";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                cities.add(rs.getString("city"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cities;
    }

    // 添加新城市天气数据
    public boolean addCityWeather(String city, WeatherInfo weather) {
        String sql = "INSERT INTO weather_data (city, temperature, weather_condition, wind_direction, wind_speed, humidity) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, city);
            pstmt.setString(2, weather.getTemperature());
            pstmt.setString(3, weather.getWeather());
            pstmt.setString(4, weather.getWindDirection());
            pstmt.setString(5, weather.getWindSpeed());
            pstmt.setString(6, weather.getHumidity());

            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 删除城市天气数据
    public boolean deleteCityWeather(String city) {
        String sql = "DELETE FROM weather_data WHERE city = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, city);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // 获取天气更新日志
    public List<Map<String, Object>> getWeatherUpdateLogs() {
        List<Map<String, Object>> list = new ArrayList<>();
        String sql = "SELECT * FROM weather_update_log ORDER BY update_time DESC LIMIT 50";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Map<String, Object> map = new HashMap<>();
                map.put("id", rs.getInt("id"));
                map.put("city", rs.getString("city"));
                map.put("update_time", rs.getString("update_time"));
                map.put("operator", rs.getString("operator"));
                list.add(map);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("数据库连接已关闭");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}