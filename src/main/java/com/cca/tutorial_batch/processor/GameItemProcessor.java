package com.cca.tutorial_batch.processor;

import com.cca.tutorial_batch.model.Game;
import com.cca.tutorial_batch.model.GameInStock;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.item.ItemProcessor;

@Slf4j
public class GameItemProcessor implements ItemProcessor<Game, GameInStock> {


    @Override
    public GameInStock process(final Game item) throws Exception {

        String title = item.getTitle();
        Integer stock = item.getStock();
        String disponibility = (stock > 0) ? "Available" : "Not Available";

        GameInStock gameInStock = new GameInStock(title, disponibility);
        log.info("Converting ( {} ) into ( {} )", item, gameInStock);

        return gameInStock;
    }
}
