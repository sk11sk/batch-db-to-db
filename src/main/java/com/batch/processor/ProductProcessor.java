package com.batch.processor;

import com.batch.Dto.ProductDto;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ProductProcessor {

    @Bean
    public ItemProcessor<ProductDto, ProductDto> processor() {
        return item -> {
            // Example transformation: convert productName to uppercase
            item.setProductName(item.getProductName().toUpperCase());
            return item;
        };
    }
}
