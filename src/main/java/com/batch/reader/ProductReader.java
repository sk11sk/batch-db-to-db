package com.batch.reader;

import com.batch.Dto.ProductDto;
import org.springframework.batch.item.database.JdbcPagingItemReader;
import org.springframework.batch.item.database.Order;
import org.springframework.batch.item.database.builder.JdbcPagingItemReaderBuilder;
import org.springframework.batch.item.database.support.MySqlPagingQueryProvider;
import org.springframework.batch.item.database.support.SqlPagingQueryProviderFactoryBean;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.BeanPropertyRowMapper;

import javax.sql.DataSource;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class ProductReader {


        @Bean
        public JdbcPagingItemReader<ProductDto> reader(@Qualifier("primaryDataSource") DataSource dataSource) {

            // Build Paging Query Provider
            MySqlPagingQueryProvider queryProvider = new MySqlPagingQueryProvider();
            queryProvider.setSelectClause(
                    "product_id," +
                            "product_name," +
                            "product_category," +
                            "quantity," +
                            "price," +
                            "barcode"
            );
            queryProvider.setFromClause("FROM product");

            // sorting must use real DB column names
            Map<String, Order> sortKeys = new HashMap<>();
            sortKeys.put("product_id", Order.ASCENDING);
            queryProvider.setSortKeys(sortKeys);

            // Build the reader
            return new JdbcPagingItemReaderBuilder<ProductDto>()
                    .name("productReader")
                    .dataSource(dataSource)
                    .queryProvider(queryProvider)
                    .pageSize(10)
                    .rowMapper(new BeanPropertyRowMapper<>(ProductDto.class))
                    .build();
        }
    }



// you can use row mapper also


