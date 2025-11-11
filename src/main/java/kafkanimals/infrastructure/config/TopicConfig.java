package kafkanimals.infrastructure.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class TopicConfig {
    public static final String ANIMALS_TOPIC = "animals";

    @Bean
    public NewTopic animalsTopic() {
        return new NewTopic(ANIMALS_TOPIC, 3, (short) 1);
    }
}
