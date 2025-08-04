package ir.maktabsharif127.elasticsearch.entities;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.ToString;
import lombok.experimental.SuperBuilder;
import org.springframework.data.elasticsearch.annotations.*;
import org.springframework.data.elasticsearch.core.join.JoinField;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@ToString
@Document(indexName = "customers")
public class Customer extends User {

    @Field(type = FieldType.Date, pattern = "yyyy-MM-dd")
    private LocalDate birthDate;

}
