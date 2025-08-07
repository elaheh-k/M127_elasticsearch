package ir.maktabsharif127.elasticsearch.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@SuperBuilder
@Document(indexName = "orders")
@ToString
@JsonIgnoreProperties(ignoreUnknown = true)
public class Order extends BaseDocument {

    @Field(type = FieldType.Long)
    private Long customerId;

    @Field(type = FieldType.Nested)
    private List<Product> products;

    @Field(type = FieldType.Double)
    private Double totalPrice;

    @Field(type = FieldType.Text)
    private Status status;

    public void setTotalPrice() {
        this.totalPrice = products.stream().mapToDouble(Product::getPrice).sum();
    }
}
