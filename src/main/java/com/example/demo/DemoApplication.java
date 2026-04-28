package com.example.demo;

import org.apache.shardingsphere.driver.api.yaml.YamlShardingSphereDataSourceFactory;

import javax.sql.DataSource;
import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Objects;

public class DemoApplication {
    public static void main(String[] args) throws SQLException, IOException {
        // 1. 加载配置文件
        File yamlFile = new File(Objects.requireNonNull(DemoApplication.class.getResource("/sharding-mysql-10m.yaml")).getFile());

        // 2. 创建 DataSource
        DataSource dataSource = YamlShardingSphereDataSourceFactory.createDataSource(yamlFile);

        // 3. 获取连接并执行 SQL
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement("SELECT 1");
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("连接成功，结果：" + rs.getInt(1));
            }
        }

    }
}
