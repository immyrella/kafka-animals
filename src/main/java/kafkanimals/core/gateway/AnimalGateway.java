package kafkanimals.core.gateway;

import kafkanimals.core.domain.Animal;

public interface AnimalGateway {
    void publish(Animal animal);
}
