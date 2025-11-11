package kafkanimals.core.usecase;

import kafkanimals.core.domain.Animal;
import kafkanimals.core.gateway.AnimalGateway;

public class RegisterAnimalUseCase {

    private final AnimalGateway animalGateway;

    public RegisterAnimalUseCase(AnimalGateway animalGateway) {
        this.animalGateway = animalGateway;
    }

    public void execute(Animal animal) {
        animalGateway.publish(animal);
    }
}
