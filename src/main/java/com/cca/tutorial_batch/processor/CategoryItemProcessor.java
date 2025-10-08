package com.cca.tutorial_batch.processor;

import com.cca.tutorial_batch.model.Category;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.ItemProcessor;

@Slf4j
public class CategoryItemProcessor implements ItemProcessor<Category, Category> {

    @Override
    public Category process(final Category category) {
        String name = category.getName().toUpperCase();
        String type = category.getType().toUpperCase();
        String characteristics = category.getCharacteristics().toUpperCase();

        Category transformedCategory = new Category(name, type, characteristics);
        log.info("Converting ( {} ) into ( {} )", category, transformedCategory);

        return transformedCategory;
    }
}
