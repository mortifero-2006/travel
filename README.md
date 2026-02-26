旅行管理系统 (Travel Management System)

一、项目简介

旅行管理系统是一款基于Java Swing开发的桌面应用程序，旨在为用户提供一站式的旅行规划服务。系统整合了天气查询、景点浏览和出行建议三大核心功能，通过MySQL数据库实现数据的持久化存储和管理，帮助用户高效规划旅行行程。

https://img.shields.io/badge/Java-8+-orange
https://img.shields.io/badge/GUI-Swing-blue
https://img.shields.io/badge/Database-MySQL-green
https://img.shields.io/badge/License-MIT-yellow

二、功能特性

1）天气查询模块

城市天气实时查询包括：温度、天气状况、风向风速、湿度等详细信息

城市下拉选择，避免输入错误

2）景点浏览模块

全国著名景点展示、按城市搜索景点、景点详细信息查看、按评分排序展示、门票价格和最佳季节提示

3）出行建议模块

分类展示出行建议（行前准备、注意事项、省钱技巧等）、详细的建议内容说明、按类别快速切换查看

4）用户管理

用户注册和登录、密码加密存储、会话管理

三、问题与解决方案

问题：信息分散    解决方案：整合天气、景点、建议三大功能于一体

问题：数据时效性	 解决方案：数据库实时更新，管理员维护最新数据

问题：个性化需求	 解决方案：按城市搜索，精准获取信息

问题：用户体验	   解决方案：统一界面，简洁操作流程

问题：数据管理	   解决方案：集中式数据库管理，便于维护

四、应用场景

个人旅行规划：一站式获取目的地所有信息
景区信息管理：管理员维护景区数据
企业差旅管理：员工出差行程安排

五、技术栈

前端：Java Swing
后端：Java SE 8+
数据库：MySQL 5.7+
构建工具：Maven
JDBC驱动：MySQL Connector/J 8.0.33

六、安装部署

环境要求
JDK 1.8 或更高版本
MySQL 5.7 或更高版本

七、数据库结构

用户表 (users)
字段	类型	说明
id	INT	主键
username	VARCHAR(50)	用户名
password	VARCHAR(50)	密码
email	VARCHAR(100)	邮箱
create_time	TIMESTAMP	创建时间
景点表 (attractions)
字段	类型	说明
id	INT	主键
name	VARCHAR(100)	景点名称
city	VARCHAR(50)	所在城市
description	TEXT	详细描述
best_season	VARCHAR(50)	最佳季节
ticket_price	DECIMAL(10,2)	门票价格
rating	DECIMAL(2,1)	评分
天气表 (weather_data)
字段	类型	说明
id	INT	主键
city	VARCHAR(50)	城市
temperature	VARCHAR(20)	温度
weather_condition	VARCHAR(50)	天气状况
wind_direction	VARCHAR(30)	风向
wind_speed	VARCHAR(30)	风速
humidity	VARCHAR(20)	湿度
update_time	TIMESTAMP	更新时间

八、使用指南

1. 用户注册/登录
首次使用需注册账号、注册信息包括用户名、密码、邮箱，登录后进入主界面
2. 天气查询
从下拉框选择城市、点击"查询天气"查看详细信息、管理员可点击"管理天气"修改数据
3. 景点浏览
查看所有景点列表、输入城市名搜索景点、点击景点查看详细信息、按评分排序展示
4. 出行建议
左侧列表选择建议类别、右侧显示详细建议内容、涵盖行前准备、注意事项等
九、未来规划
增加酒店预订功能、添加交通查询模块、支持用户评价景点、导出行程为PDF

欢迎贡献代码或提出建议！
