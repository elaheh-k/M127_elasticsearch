package ir.maktabsharif127.elasticsearch.entities;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.domain.Persistable;
import org.springframework.data.elasticsearch.annotations.DateFormat;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
public abstract class BaseDocument implements Persistable<Long> {

    @Id
    @Field(type = FieldType.Keyword)
    private Long id;

    @Field(type = FieldType.Date, format = DateFormat.date_hour_minute_second_millis)
    @CreatedDate
    private LocalDateTime creationDate;

    @Field(type = FieldType.Date, format = DateFormat.date_hour_minute_second_millis)
    @LastModifiedBy
    private LocalDateTime modificationDate;

    @Override
    public boolean isNew() {
        return id == null || creationDate == null;
    }
}
