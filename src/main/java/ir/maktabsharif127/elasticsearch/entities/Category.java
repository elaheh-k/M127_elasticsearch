package ir.maktabsharif127.elasticsearch.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.jspecify.annotations.Nullable;
import org.springframework.data.elasticsearch.annotations.*;
import org.springframework.data.elasticsearch.core.join.JoinField;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
@Document(indexName = "categories")
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
@Setting(shards = 3)
@Routing("routing")
public class Category extends BaseDocument{
    private String name;

    @JoinTypeRelations(
            relations = {
                    @JoinTypeRelation(parent = "baseCat", children = "subCat"),
                    @JoinTypeRelation(parent = "subCat", children = "subSubCat")
            }
    )
    private JoinField<Long> relation;


    @Field(type = FieldType.Keyword)
    private Long routing;

}
