// WeatherDataManager.java
package util;

public class WeatherDataManager {

    public static class WeatherInfo {
        private String city;
        private String temperature;
        private String weather;
        private String windDirection;
        private String windSpeed;
        private String humidity;
        private String updateTime;

        // Constructors
        public WeatherInfo() {}

        public WeatherInfo(String city, String temperature, String weather,
                           String windDirection, String windSpeed, String humidity) {
            this.city = city;
            this.temperature = temperature;
            this.weather = weather;
            this.windDirection = windDirection;
            this.windSpeed = windSpeed;
            this.humidity = humidity;
            this.updateTime = "手动录入";
        }

        // Getters and Setters
        public String getCity() { return city; }
        public void setCity(String city) { this.city = city; }

        public String getTemperature() { return temperature; }
        public void setTemperature(String temperature) { this.temperature = temperature; }

        public String getWeather() { return weather; }
        public void setWeather(String weather) { this.weather = weather; }

        public String getWindDirection() { return windDirection; }
        public void setWindDirection(String windDirection) { this.windDirection = windDirection; }

        public String getWindSpeed() { return windSpeed; }
        public void setWindSpeed(String windSpeed) { this.windSpeed = windSpeed; }

        public String getHumidity() { return humidity; }
        public void setHumidity(String humidity) { this.humidity = humidity; }

        public String getUpdateTime() { return updateTime; }
        public void setUpdateTime(String updateTime) { this.updateTime = updateTime; }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("═══════════════════════════════\n");
            sb.append("         ").append(city).append("天气信息\n");
            sb.append("═══════════════════════════════\n");
            sb.append("🌡️  温度：").append(temperature).append("\n");
            sb.append("☁️  天气：").append(weather).append("\n");
            sb.append("🧭 风向：").append(windDirection).append("\n");
            sb.append("💨 风速：").append(windSpeed).append("\n");
            sb.append("💧 湿度：").append(humidity).append("\n");
            sb.append("───────────────────────────\n");
            sb.append("⏰ 最后更新：").append(updateTime).append("\n");
            sb.append("═══════════════════════════════");
            return sb.toString();
        }
    }

    // 生成模拟天气数据（用于测试或手动更新）
    public static WeatherInfo generateMockWeatherData(String city) {
        WeatherInfo weather = new WeatherInfo();
        weather.setCity(city);

        // 根据城市名生成不同的模拟数据
        String[] temperatures = {"15℃", "18℃", "22℃", "25℃", "28℃", "30℃", "32℃", "20℃"};
        String[] conditions = {"晴", "多云", "阴", "小雨", "中雨", "大雨", "雷阵雨", "雾"};
        String[] windDirections = {"北风", "东北风", "东风", "东南风", "南风", "西南风", "西风", "西北风"};
        String[] windSpeeds = {"5km/h", "8km/h", "10km/h", "12km/h", "15km/h", "18km/h", "20km/h", "25km/h"};
        String[] humidities = {"40%", "45%", "50%", "55%", "60%", "65%", "70%", "75%", "80%", "85%"};

        // 使用城市名的hashCode来确保同一个城市每次生成相同的数据
        int hash = Math.abs(city.hashCode());

        weather.setTemperature(temperatures[hash % temperatures.length]);
        weather.setWeather(conditions[hash % conditions.length]);
        weather.setWindDirection(windDirections[hash % windDirections.length]);
        weather.setWindSpeed(windSpeeds[hash % windSpeeds.length]);
        weather.setHumidity(humidities[hash % humidities.length]);
        weather.setUpdateTime("模拟数据");

        return weather;
    }

    // 根据季节生成天气数据
    public static WeatherInfo generateSeasonalWeather(String city, String season) {
        WeatherInfo weather = new WeatherInfo();
        weather.setCity(city);

        switch (season.toLowerCase()) {
            case "spring":
                weather.setTemperature("18℃");
                weather.setWeather("多云转晴");
                weather.setWindDirection("东风");
                weather.setWindSpeed("10km/h");
                weather.setHumidity("55%");
                break;
            case "summer":
                weather.setTemperature("30℃");
                weather.setWeather("晴转雷阵雨");
                weather.setWindDirection("南风");
                weather.setWindSpeed("8km/h");
                weather.setHumidity("75%");
                break;
            case "autumn":
                weather.setTemperature("22℃");
                weather.setWeather("晴");
                weather.setWindDirection("北风");
                weather.setWindSpeed("12km/h");
                weather.setHumidity("50%");
                break;
            case "winter":
                weather.setTemperature("5℃");
                weather.setWeather("阴");
                weather.setWindDirection("西北风");
                weather.setWindSpeed("15km/h");
                weather.setHumidity("40%");
                break;
            default:
                return generateMockWeatherData(city);
        }

        weather.setUpdateTime("季节模拟");
        return weather;
    }
}