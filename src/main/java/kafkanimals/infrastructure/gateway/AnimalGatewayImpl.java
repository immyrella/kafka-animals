package kafkanimals.infrastructure.gateway;

import kafkanimals.core.domain.Animal;
import kafkanimals.core.gateway.AnimalGateway;
import kafkanimals.infrastructure.config.TopicConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class AnimalGatewayImpl implements AnimalGateway {

    private static final Logger log = LoggerFactory.getLogger(AnimalGatewayImpl.class);

    private final KafkaTemplate<String, String> kafkaTemplate;

    public AnimalGatewayImpl(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public void publish(Animal animal) {
        kafkaTemplate.send(TopicConfig.ANIMALS_TOPIC, animal.species(), animal.name())
                .whenComplete((res, ex) -> {
                    if (ex == null) {
                        log.info("Published species={} name='{}' partition={} offset={}",
                                animal.species(), animal.name(),
                                res.getRecordMetadata().partition(),
                                res.getRecordMetadata().offset());
                    } else {
                        log.error("Publish failed", ex);
                    }
                });
    }
}