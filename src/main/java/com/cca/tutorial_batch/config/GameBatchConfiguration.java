package com.cca.tutorial_batch.config;

import com.cca.tutorial_batch.listener.JobCategoryCompletionNotificationListener;
import com.cca.tutorial_batch.model.Author;
import com.cca.tutorial_batch.model.Category;
import com.cca.tutorial_batch.model.Game;
import com.cca.tutorial_batch.model.GameInStock;
import com.cca.tutorial_batch.processor.GameItemProcessor;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.database.JdbcCursorItemReader;
import org.springframework.batch.item.database.builder.JdbcCursorItemReaderBuilder;
import org.springframework.batch.item.file.builder.FlatFileItemWriterBuilder;
import org.springframework.batch.item.file.transform.PassThroughLineAggregator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;

@Configuration
public class GameBatchConfiguration {

    @Bean
    public JdbcCursorItemReader<Game> readerGame(DataSource dataSource) {

        return new JdbcCursorItemReaderBuilder<Game>()
                .name("gameItemReader")
                .dataSource(dataSource)
                .sql("SELECT * FROM game")
                .dataRowMapper(Game.class)
                .build();
    }

    @Bean
    public ItemProcessor<Game, GameInStock> processorGame() {
        return new GameItemProcessor();
    }

    @Bean
    public ItemWriter<GameInStock> writerGame() {
        return  new FlatFileItemWriterBuilder<GameInStock>().name("writerGame")
                .resource(new FileSystemResource("target/test-outputs/game-output.txt"))
                .lineAggregator(new PassThroughLineAggregator<>())
                .build();
    }


    @Bean
    public Step step1Game(JobRepository jobRepository, PlatformTransactionManager transactionManager, ItemReader<Game> readerGame, ItemProcessor<Game, GameInStock> processorGame, ItemWriter<GameInStock> writerGame) {
        return new StepBuilder("step1Game", jobRepository)
                .<Game, GameInStock> chunk(10, transactionManager)
                .reader(readerGame)
                .processor(processorGame)
                .writer(writerGame)
                .build();
    }

    @Bean
    public Job jobGame(JobRepository jobRepository, Step step1Game) {
        return new JobBuilder("jobGame", jobRepository)
                .incrementer(new RunIdIncrementer())
                .flow(step1Game)
                .end()
                .build();
    }

}
