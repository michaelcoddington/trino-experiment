package org.coddington;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TrinoConfig {

    @Bean
    SimpleTrinoEmbedded trino() throws Exception {
        var trino = new SimpleTrinoEmbedded();
        trino.start();
        return trino;
    }

}
