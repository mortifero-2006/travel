-- 创建数据库
CREATE DATABASE IF NOT EXISTS travel_system;
USE travel_system;

-- 用户表
CREATE TABLE users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL,
    email VARCHAR(100),
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 景点信息表
CREATE TABLE attractions (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    city VARCHAR(50),
    description TEXT,
    best_season VARCHAR(50),
    ticket_price DECIMAL(10,2),
    rating DECIMAL(2,1),
    image_path VARCHAR(255)
);

-- 出行建议表
CREATE TABLE travel_tips (
    id INT PRIMARY KEY AUTO_INCREMENT,
    category VARCHAR(50),
    title VARCHAR(200),
    content TEXT,
    create_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 天气数据表
CREATE TABLE weather_data (
    id INT PRIMARY KEY AUTO_INCREMENT,
    city VARCHAR(50) NOT NULL,
    temperature VARCHAR(20),
    weather_condition VARCHAR(50),
    wind_direction VARCHAR(30),
    wind_speed VARCHAR(30),
    humidity VARCHAR(20),
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    UNIQUE KEY unique_city (city)
);

-- 天气更新日志表
CREATE TABLE weather_update_log (
    id INT PRIMARY KEY AUTO_INCREMENT,
    city VARCHAR(50),
    update_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    operator VARCHAR(50) DEFAULT 'system'
);

-- 插入示例景点数据
INSERT INTO attractions (name, city, description, best_season, ticket_price, rating) VALUES
('故宫博物院', '北京', '中国明清两代的皇家宫殿，旧称紫禁城，是世界上现存规模最大、保存最为完整的木质结构古建筑之一。', '春秋', 60.00, 4.8),
('八达岭长城', '北京', '世界七大奇迹之一，中华民族的象征，明代长城的精华段落。', '春秋', 45.00, 4.9),
('西湖', '杭州', '人间天堂，风景如画，包含苏堤春晓、断桥残雪等著名景点。', '四季', 0.00, 4.7),
('外滩', '上海', '上海的标志性景点，汇集了不同时期风格的建筑，夜景迷人。', '春秋', 0.00, 4.6),
('秦始皇兵马俑', '西安', '世界第八大奇迹，规模宏大，气势磅礴，被誉为世界考古史上最伟大的发现之一。', '春秋', 120.00, 4.9),
('鼓浪屿', '厦门', '海上花园，汇集了中西建筑风格，充满文艺气息。', '春秋', 35.00, 4.7),
('都江堰', '成都', '世界文化遗产，中国古代水利工程的杰出代表，至今仍在发挥作用。', '四季', 80.00, 4.6),
('中山陵', '南京', '中国近代伟大的民主革命先行者孙中山先生的陵寝。', '春秋', 0.00, 4.5),
('黄鹤楼', '武汉', '江南三大名楼之一，因崔颢的《黄鹤楼》诗而闻名天下。', '春秋', 70.00, 4.5),
('小蛮腰', '广州', '广州塔的昵称，是现代广州的地标性建筑，可俯瞰全城景色。', '秋冬', 150.00, 4.6);

-- 插入出行建议数据
INSERT INTO travel_tips (category, title, content) VALUES
('行前准备', '出行必备物品清单', '1. 身份证件（身份证、护照等）\n2. 手机、充电器、充电宝\n3. 常用药品（感冒药、止泻药、创可贴等）\n4. 换洗衣物（根据目的地天气准备）\n5. 防晒用品（防晒霜、太阳镜、遮阳帽）\n6. 洗漱用品（牙刷、牙膏、毛巾等）\n7. 雨具（雨伞或雨衣）\n8. 少量现金和银行卡'),
('注意事项', '旅游安全提示', '1. 保管好贵重物品，随身携带\n2. 注意交通安全，遵守交通规则\n3. 购买旅游保险，以防意外\n4. 保持通讯畅通，告知亲友行程\n5. 注意饮食卫生，避免食物中毒\n6. 尊重当地风俗习惯\n7. 遵守景区规定，不随意涂鸦\n8. 遇到紧急情况及时求助'),
('省钱技巧', '如何节省旅游开支', '1. 提前预订机票酒店，享受优惠\n2. 选择淡季出行，避开高峰期\n3. 使用公共交通工具代替打车\n4. 结伴出行分摊住宿和交通费用\n5. 预订包含早餐的酒店\n6. 关注景区优惠活动，使用学生证等\n7. 选择当地特色小吃而非高档餐厅\n8. 合理安排行程，避免重复往返'),
('交通指南', '各种交通方式优缺点', '飞机：速度快，适合远距离，但价格较高，受天气影响\n火车：价格适中，安全性高，可欣赏沿途风景，但耗时较长\n汽车：灵活方便，可随时停靠，但长途疲劳，受路况影响\n轮船：舒适悠闲，可欣赏海景，但速度慢，受天气影响大\n地铁：快捷准时，避免堵车，但高峰期拥挤\n公交：价格便宜，线路覆盖广，但速度慢，容易堵车'),
('住宿选择', '如何选择合适的住宿', '酒店：服务完善，设施齐全，价格相对较高\n民宿：价格实惠，有家的感觉，但设施可能简单\n青年旅舍：价格便宜，适合背包客，但需共用设施\n度假村：环境优美，设施完善，适合休闲度假\n公寓式酒店：有厨房和客厅，适合家庭出游');

-- 插入默认天气数据
INSERT INTO weather_data (city, temperature, weather_condition, wind_direction, wind_speed, humidity) VALUES
('北京', '18℃', '晴', '北风', '15km/h', '45%'),
('上海', '22℃', '多云', '东风', '12km/h', '65%'),
('广州', '28℃', '小雨', '南风', '10km/h', '80%'),
('深圳', '27℃', '多云', '东南风', '8km/h', '75%'),
('杭州', '20℃', '阴', '东北风', '10km/h', '70%'),
('成都', '19℃', '小雨', '北风', '5km/h', '85%'),
('西安', '16℃', '晴', '西北风', '12km/h', '40%'),
('厦门', '24℃', '多云', '东风', '10km/h', '72%'),
('南京', '21℃', '多云', '东风', '8km/h', '68%'),
('武汉', '23℃', '阴', '北风', '10km/h', '66%'),
('重庆', '20℃', '雾', '北风', '5km/h', '82%'),
('天津', '17℃', '晴', '西北风', '14km/h', '43%'),
('苏州', '22℃', '多云', '东风', '10km/h', '69%'),
('桂林', '25℃', '小雨', '南风', '8km/h', '78%'),
('昆明', '18℃', '晴', '西南风', '12km/h', '50%');