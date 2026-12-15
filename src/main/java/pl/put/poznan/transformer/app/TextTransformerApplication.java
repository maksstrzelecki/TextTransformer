package pl.put.poznan.transformer.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import pl.put.poznan.transformer.logic.TextTransformer;

@SpringBootApplication(scanBasePackages = "pl.put.poznan.transformer")
public class TextTransformerApplication {

    public static void main(String[] args) {
        SpringApplication.run(TextTransformerApplication.class, args);
    }

    @Bean
    public TextTransformer textTransformer() {
        return TextTransformer.standard();
    }
}
