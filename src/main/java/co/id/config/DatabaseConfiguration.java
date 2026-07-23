package co.id.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import java.io.File;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

/**
 *
 * @author dzikr
 */
public class DatabaseConfiguration {
    private static HikariDataSource hikariDataSource;
    
    static{
        try(InputStream inputStream = DatabaseConfiguration.class.getClassLoader().getResourceAsStream("connection.properties")){
            Properties properties = new Properties();
            properties.load(inputStream);
            
            //Resolve path absolut untuk SQLite
            String rawURL = properties.getProperty("jdbc.url");
            
            if(rawURL != null && rawURL.startsWith("jdbc:sqlite:")){
                String baseDir = System.getProperty("user.dir"); // folder kerja
                String relativePath = rawURL.substring("jdbc:sqlite:".length());
                String absolutPath = baseDir + File.separator + relativePath;
                properties.setProperty("jdbc.url", "jdbc:sqlite:" + absolutPath);
            }
           
           HikariConfig hikariConfig =  new HikariConfig();
           hikariConfig.setDriverClassName(properties.getProperty("jdbc.driver"));
           hikariConfig.setJdbcUrl(properties.getProperty("jdbc.url"));
           hikariConfig.setConnectionTimeout(Long.parseLong(properties.getProperty("jdbc.pool.timeout")));
           hikariConfig.setMaximumPoolSize(Integer.parseInt(properties.getProperty("jdbc.pool.max")));
           hikariConfig.setMinimumIdle(Integer.parseInt(properties.getProperty("jdbc.pool.min")));
           
           hikariDataSource = new HikariDataSource(hikariConfig);
           
           try(Connection connection = hikariDataSource.getConnection(); Statement statement = connection.createStatement()){
               statement.execute("PRAGMA journal_mode = WAL;");
           }
        }catch(Exception exception){
            exception.printStackTrace();
        }
    }
    
    protected Connection getConnection() throws SQLException{
        return hikariDataSource.getConnection();
    }
}
