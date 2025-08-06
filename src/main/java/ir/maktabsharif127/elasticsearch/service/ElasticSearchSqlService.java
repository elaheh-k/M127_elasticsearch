package ir.maktabsharif127.elasticsearch.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@RequiredArgsConstructor
@Service
public class ElasticSearchSqlService {
    private final RestTemplate restTemplate = new RestTemplate();

    public String executeSqlQuery(String query) {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");
        String body = "{\"query\":\"" + query + "\"}";
        HttpEntity<String> entity = new HttpEntity<>(body, headers);
        String elasticsearchUrl = "http://localhost:9200/_sql";
        ResponseEntity<String> response = restTemplate
                .exchange(elasticsearchUrl, HttpMethod.POST, entity, String.class);
        return response.getBody();
    }
}
