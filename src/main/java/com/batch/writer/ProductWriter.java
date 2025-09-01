package com.batch.writer;

import com.batch.Dto.ProductDto;
import org.springframework.batch.item.database.JdbcBatchItemWriter;
import org.springframework.batch.item.database.builder.JdbcBatchItemWriterBuilder;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;
@Configuration
public class ProductWriter {
    @Bean
    public JdbcBatchItemWriter<ProductDto> writer(@Qualifier("secondaryDataSource") DataSource dataSource) {
        return new JdbcBatchItemWriterBuilder<ProductDto>()
                .dataSource(dataSource)
                .sql("INSERT INTO product_copy (product_id, product_name, product_category, quantity, price, barcode) " +
                        "VALUES (:productId, :productName, :productCategory, :quantity, :price, :barcode)")
                .beanMapped()
                .build();
    }
}

// you can use prepared statement also