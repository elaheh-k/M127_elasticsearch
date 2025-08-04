package ir.maktabsharif127.elasticsearch;

import org.springframework.boot.SpringBootConfiguration;
import org.springframework.data.elasticsearch.client.ClientConfiguration;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchConfiguration;

@SpringBootConfiguration
public class AppConfig extends ElasticsearchConfiguration {
    @Override
    public ClientConfiguration clientConfiguration() {
//        return ClientConfiguration.create("http://localhost:9200");
        return ClientConfiguration.builder()
                .connectedTo("http://localhost:9200")
                .build();
    }
}
