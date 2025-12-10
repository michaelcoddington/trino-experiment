package org.coddington;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class Application {

    @Autowired
    private SimpleTrinoEmbedded trino;

    static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    void onReady() {
        System.out.println("Trino started");
        trino.executeQuery("SHOW SCHEMAS FROM tpch");
        trino.executeQuery("SELECT * FROM tpch.tiny.orders LIMIT 10");
        trino.executeQuery("SELECT nationkey, name, regionkey FROM tpch.tiny.nation LIMIT 5");

        System.out.println("Trino done");
    }

}
