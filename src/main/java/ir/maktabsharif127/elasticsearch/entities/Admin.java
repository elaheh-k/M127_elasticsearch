package ir.maktabsharif127.elasticsearch.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.data.elasticsearch.annotations.Document;

@AllArgsConstructor
@SuperBuilder
@Getter
@Setter
@Document(indexName = "admins")
public class Admin extends User{

}
