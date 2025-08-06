package ir.maktabsharif127.elasticsearch.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
@ToString(callSuper = true)
@Document(indexName = "customers")
@JsonIgnoreProperties(ignoreUnknown = true)
public class Customer extends User {

    @Field(type = FieldType.Date, pattern = "yyyy-MM-dd")
    private LocalDate birthDate;

}
