package dao.impl;

import dao.GenericDao;
import enums.Gender;
import models.Person;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class PersonDaoImpl implements GenericDao<Person> {
    private List<Person> people = new ArrayList<>();

    @Override
    public String add(List<Person> t) {
        people.addAll(t);
        return t.size() + " person(s) added.";
    }

    @Override
    public Person getById(Long id) {
        return people.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public List<Person> getAll() {
        return new ArrayList<>(people);
    }

    @Override
    public List<Person> sortByName(int option) {
        return people.stream()
                .sorted(option == 1
                        ? Comparator.comparing(Person::getName)
                        : Comparator.comparing(Person::getName).reversed())
                .collect(Collectors.toList());
    }

    @Override
    public List<Person> filterByGender(int option) {
        Gender gender = option == 1 ? Gender.FEMALE : Gender.MALE;
        return people.stream().filter(p -> p.getGender() == gender).collect(Collectors.toList());
    }

    @Override
    public List<Person> clear() {
        people.clear();
        return people;
    }
}
