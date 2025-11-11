package kafkanimals.entrypoint.controller;

import kafkanimals.core.domain.Animal;
import kafkanimals.core.usecase.RegisterAnimalUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/animal")
public class AnimalController {

    private final RegisterAnimalUseCase registerAnimalUseCase;


    public AnimalController(RegisterAnimalUseCase registerAnimalUseCase) {
        this.registerAnimalUseCase = registerAnimalUseCase;
    }

    @PostMapping("/{species}")
    public ResponseEntity<String> register(@PathVariable String species, @RequestBody String name) {
        registerAnimalUseCase.execute(new Animal(species, name));
        return ResponseEntity.ok("registered");
    }
}


