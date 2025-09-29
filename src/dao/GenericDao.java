package dao;

import java.util.List;

public interface GenericDao<T> {
    String add(List<T> t);
    List<T> getAll();
    T getById(Long id);
    List<T> sortByName(int option);
    List<T> filterByGender(int option);
    List<T> clear();



}
