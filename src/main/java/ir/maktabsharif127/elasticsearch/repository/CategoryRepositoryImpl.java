package ir.maktabsharif127.elasticsearch.repository;

import ir.maktabsharif127.elasticsearch.entities.Category;
import lombok.RequiredArgsConstructor;
import org.springframework.data.elasticsearch.client.elc.ElasticsearchTemplate;
import org.springframework.data.elasticsearch.client.elc.NativeQuery;
import org.springframework.data.elasticsearch.core.SearchHit;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class CategoryRepositoryImpl implements CategoryRepository {
    private final ElasticsearchTemplate elasticsearchTemplate;

    @Override
    public List<Category> findSubCategories(Long categoryId) {
        NativeQuery query = NativeQuery.builder()
                .withQuery(
                        b -> b.hasParent(p -> p
                                .parentType("baseCat")
                                .queryName("subCat")
                                .query(q -> q
                                        .term(ma -> ma.field("id").value(1L))))
                ).build();
        return elasticsearchTemplate.search(query, Category.class)
                .getSearchHits().stream().map(SearchHit::getContent).collect(Collectors.toList());
    }
}
