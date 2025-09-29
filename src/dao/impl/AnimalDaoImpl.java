package dao.impl;

import dao.GenericDao;
import enums.Gender;
import models.Animal;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class AnimalDaoImpl implements GenericDao<Animal> {
    private final List<Animal> animals = new ArrayList<>();

    @Override
    public String add(List<Animal> t) {
        animals.addAll(t);
        return t.size() + " animal(s) added";
    }

    @Override
    public List<Animal> getAll() {
        return new ArrayList<>(animals);
    }

    @Override
    public Animal getById(Long id) {
        return animals.stream()
                .filter(a->a.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Animal> sortByName(int option) {
        return animals.stream()
                .sorted(option == 1
                        ? Comparator.comparing(Animal::getName)
                        : Comparator.comparing(Animal::getName).reversed())
                .collect(Collectors.toList());
    }

    @Override
    public List<Animal> filterByGender(int option) {
        Gender gender = option == 1 ? Gender.FEMALE : Gender.MALE;
        return animals.stream()
                .filter(a -> a.getGender() == gender)
                .collect(Collectors.toList());
    }

    @Override
    public List<Animal> clear() {
        animals.clear();
        return animals;
    }
}
