package ir.maktabsharif127.elasticsearch;

import com.github.javafaker.Faker;
import ir.maktabsharif127.elasticsearch.repository.*;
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
        CategoryRepository categoryRepository = run.getBean(CategoryRepository.class);
        System.out.println("categoryRepository.findSubCategories(1L) = " + categoryRepository.findSubCategories(1L));

    }
}
