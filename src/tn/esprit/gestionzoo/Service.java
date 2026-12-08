package tn.esprit.gestionzoo;

import tn.esprit.gestionzoo.entities.Animal;

import java.util.List;

public class Service implements CRUD<Animal>{
    @Override
    public Animal create(Animal animal) {
        return null;
    }

    @Override
    public List<Animal> read(Animal animal) {

        return List.of();
    }


}
