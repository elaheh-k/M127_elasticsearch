package ir.maktabsharif127.elasticsearch;

import com.github.javafaker.Faker;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.elasticsearch.config.EnableElasticsearchAuditing;

import java.io.IOException;

@SpringBootApplication
@EnableElasticsearchAuditing
public class M127ElasticsearchApplication {
    private static final Faker faker = new Faker();

    public static void main(String[] args) throws IOException {
        ConfigurableApplicationContext run = SpringApplication.run(M127ElasticsearchApplication.class, args);
    }
}
