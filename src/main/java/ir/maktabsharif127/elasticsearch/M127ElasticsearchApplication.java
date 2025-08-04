package ir.maktabsharif127.elasticsearch;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.elasticsearch.config.EnableElasticsearchAuditing;

@SpringBootApplication
@EnableElasticsearchAuditing
public class M127ElasticsearchApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext run = SpringApplication.run(M127ElasticsearchApplication.class, args);
    }
}
