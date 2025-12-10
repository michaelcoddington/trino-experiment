package org.coddington;

import io.trino.Session;
import io.trino.plugin.tpch.TpchPlugin;
import io.trino.testing.DistributedQueryRunner;
import com.google.common.collect.ImmutableMap;
import io.trino.testing.QueryRunner;

import java.util.Map;

import static io.trino.testing.TestingSession.testSessionBuilder;

public class SimpleTrinoEmbedded {
    private QueryRunner queryRunner;

    public void start() throws Exception {
        // Create a session
        Session session = testSessionBuilder()
                .setCatalog("tpch")
                .setSchema("tiny")
                .build();

        // Create LocalQueryRunner (fully embedded, no HTTP server)
        queryRunner = DistributedQueryRunner.builder(session)
                .setWorkerCount(0)  // Single node
                .build();

        // Install TPCH plugin
        queryRunner.installPlugin(new TpchPlugin());

        // Create TPCH catalog
        queryRunner.createCatalog("tpch", "tpch",
                ImmutableMap.of("tpch.splits-per-node", "4"));

        System.out.println("Trino LocalQueryRunner started");
    }

    public void executeQuery(String sql) {
        queryRunner.execute(sql).getMaterializedRows()
                .forEach(row -> System.out.println(row));
    }

    public void registerPlugin(io.trino.spi.Plugin plugin) {
        queryRunner.installPlugin(plugin);
    }

    public void createCatalog(String catalogName, String connectorName,
                              Map<String, String> properties) {
        queryRunner.createCatalog(catalogName, connectorName, properties);
    }
}
