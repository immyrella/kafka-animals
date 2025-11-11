package kafkanimals.infrastructure.consumer;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class AnimalConsumer {

    private static final Logger log = LoggerFactory.getLogger(AnimalConsumer.class);
    private static final String ANIMALS_TOPIC = "animals";

    @KafkaListener(topics = ANIMALS_TOPIC, groupId = "animals-group")
    public void onAnimal(ConsumerRecord<String, String> record) {
        log.info("Consumed partition={} offset={} species={} name='{}'",
                record.partition(), record.offset(), record.key(), record.value());
    }
}
