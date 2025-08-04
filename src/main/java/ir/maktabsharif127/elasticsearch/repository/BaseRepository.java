package ir.maktabsharif127.elasticsearch.repository;

import ir.maktabsharif127.elasticsearch.entities.BaseDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.data.repository.NoRepositoryBean;

@NoRepositoryBean
public interface BaseRepository<T extends BaseDocument> extends ElasticsearchRepository<T, Long> {
}
