package kafkanimals.infrastructure.config;

import kafkanimals.core.gateway.AnimalGateway;
import kafkanimals.core.usecase.RegisterAnimalUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public RegisterAnimalUseCase registerAnimalUseCase(AnimalGateway animalGateway) {
        return new RegisterAnimalUseCase(animalGateway);
    }
}
