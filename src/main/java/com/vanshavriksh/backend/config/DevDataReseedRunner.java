package com.vanshavriksh.backend.config;

import javax.sql.DataSource;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DevDataReseedRunner implements CommandLineRunner {

    private final JdbcTemplate jdbcTemplate;
    private final DataSource dataSource;

    @Value("${app.dev.reseed-on-start:false}")
    private boolean reseedOnStart;

    @Override
    public void run(String... args) {
        if (!reseedOnStart) {
            return;
        }

        jdbcTemplate.execute("TRUNCATE TABLE parent_child_relations, marriages, members, app_users, gallery_images, news_updates RESTART IDENTITY CASCADE");

        ResourceDatabasePopulator populator = new ResourceDatabasePopulator();
        populator.addScript(new ClassPathResource("data.sql"));
        populator.execute(dataSource);
    }
}
