package service.Impl;

import dao.GenericDao;
import dao.impl.PersonDaoImpl;
import db.Database;
import enums.Gender;
import models.Animal;
import models.Person;
import service.GenericService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class PersonServiceImpl implements GenericService<Person>{

    private final GenericDao<Person> personDao = new PersonDaoImpl();

    @Override
    public String add(List<Person> t) {
        return personDao.add(t);
    }

    @Override
    public Person getById(Long id) {
        return personDao.getById(id);
    }

    @Override
    public List<Person> getAll() {
        return personDao.getAll();
    }

    @Override
    public List<Person> sortByName(int option) {
        return personDao.sortByName(option);
    }

    @Override
    public List<Person> filterByGender(int option) {
        return personDao.filterByGender(option);
    }

    @Override
    public List<Person> clear() {
        return personDao.clear();
    }
}
