package Jdbc1;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import javax.sql.DataSource;

public class DB {
    private static final HikariDataSource ds;
    static {
        HikariConfig cfg = new HikariConfig();
        cfg.setJdbcUrl("jdbc:mysql://localhost:3306/dao");
        cfg.setUsername("root");
        cfg.setPassword("password");
        cfg.setMaximumPoolSize(10);
        ds = new HikariDataSource(cfg);
    }

    public static DataSource getDataSource() {
        return ds;
    }
}
