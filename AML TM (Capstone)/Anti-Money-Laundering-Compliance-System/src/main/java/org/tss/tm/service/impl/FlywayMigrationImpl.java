package org.tss.tm.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.flywaydb.core.Flyway;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.tss.tm.service.interfaces.FlywayMigration;

import javax.sql.DataSource;

@Service
@Slf4j
@RequiredArgsConstructor
public class FlywayMigrationImpl implements FlywayMigration {

    private final DataSource dataSource;

    @Override
    public void migrateSchema(String schema) {

        Flyway flywayTenant = Flyway.configure()
                .dataSource(dataSource)
                .schemas(schema)
                .locations("classpath:db/migration/tenant")
                .baselineOnMigrate(true)
                .validateOnMigrate(false)
                .load();
        flywayTenant.repair();
        flywayTenant.migrate();

    }
}
