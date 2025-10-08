package com.cca.tutorial_batch.processor;

import com.cca.tutorial_batch.model.Author;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.ItemProcessor;

@Slf4j
public class AuthorItemProcessor implements ItemProcessor<Author, Author> {

    @Override
    public Author process(final Author author) {
        String name = author.getName();
        String nationality = author.getNationality().toLowerCase() + "_" + author.getNationality().toUpperCase();

        Author transformedAuthor = new Author(name, nationality);
        log.info("Converting ( {} ) into ( {} )", author, transformedAuthor);

        return transformedAuthor;
    }
}
