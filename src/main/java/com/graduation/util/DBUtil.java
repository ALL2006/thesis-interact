package com.graduation.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

/**
 * 数据库连接工具类
 */
public class DBUtil {
    private static String url;
    private static String username;
    private static String password;

    static {
        try {
            Properties props = new Properties();
            InputStream is = DBUtil.class.getClassLoader().getResourceAsStream("dbconfig.properties");
            if (is == null) {
                throw new RuntimeException("找不到数据库配置文件 dbconfig.properties");
            }
            props.load(is);

            url = props.getProperty("db.url");
            username = props.getProperty("db.username");
            password = props.getProperty("db.password");

            // 加载MySQL驱动 (MySQL 8.0+)
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException("数据库配置初始化失败: " + e.getMessage());
        }
    }

    /**
     * 获取数据库连接
     */
    public static Connection getConnection() throws SQLException {
        System.out.println("========== 数据库连接 ==========");
        System.out.println("URL: " + url);
        System.out.println("用户名: " + username);
        System.out.println("密码: " + (password != null && password.isEmpty() ? "(空)" : "(***" + password.length() + "字符***)"));
        try {
            Connection conn = DriverManager.getConnection(url, username, password);
            System.out.println("数据库连接成功！");
            return conn;
        } catch (SQLException e) {
            System.out.println("========== 数据库连接失败 ==========");
            System.out.println("错误代码: " + e.getErrorCode());
            System.out.println("SQL状态: " + e.getSQLState());
            System.out.println("错误消息: " + e.getMessage());
            e.printStackTrace(System.out);
            throw e;
        }
    }

    /**
     * 关闭资源
     */
    public static void close(Connection conn, Statement stmt, ResultSet rs) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        if (stmt != null) {
            try {
                stmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 关闭资源 (无ResultSet)
     */
    public static void close(Connection conn, Statement stmt) {
        close(conn, stmt, null);
    }

    /**
     * 获取数据库连接URL（用于测试）
     */
    public static String getUrl() {
        return url;
    }

    /**
     * 获取数据库用户名（用于测试）
     */
    public static String getUsername() {
        return username;
    }
}
