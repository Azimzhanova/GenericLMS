package service.Impl;

import dao.GenericDao;
import dao.impl.AnimalDaoImpl;
import db.Database;
import enums.Gender;
import models.Animal;
import service.GenericService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AnimalServiceImpl implements GenericService<Animal> {
    private final GenericDao<Animal> animalDao = new AnimalDaoImpl();

    @Override
    public String add(List<Animal> t) {
        return animalDao.add(t);
    }

    @Override
    public Animal getById(Long id) {
        return animalDao.getById(id);
    }

    @Override
    public List<Animal> getAll() {
        return animalDao.getAll();
    }

    @Override
    public List<Animal> sortByName(int option) {
        return animalDao.sortByName(option);
    }

    @Override
    public List<Animal> filterByGender(int option) {
        return animalDao.filterByGender(option);
    }

    @Override
    public List<Animal> clear() {
        return animalDao.clear();
    }
}
