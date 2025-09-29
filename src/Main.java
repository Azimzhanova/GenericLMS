import enums.Gender;
import models.Animal;
import models.Person;
import service.GenericService;
import service.Impl.AnimalServiceImpl;
import service.Impl.PersonServiceImpl;

import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ///  1) Жаны проект тузунуз.
        ///  2) 3 жаны пакет тузунуз - model, dao, service
        ///  3) model пакеттин ичине Person, Animal деген класс тузунуз, свойствалары - id, name, age, Gender .
        ///  - Genderди enum кылып башка пакетке тузуп койсонуз болот.
        ///  5) service пакеттин ичине GenericService деген generic interface тузунуз жана impl деген пакет тузуп коюнуз.
        ///  6) GenericServiceтин ичинде 7 метод болот:
        ///  String add(List<T>t);
        ///  T getById(Long id);
        ///  List<T> getAll();
        ///  List<T> sortByName(); 1 ди басканда ascending, 2 ни басканда descending кылып сорттосун
        ///  List<T> filterByGender(); 1 ди басканда female, 2 ни басканда male кылып фильтрлесин
        ///  List<T> clear();
        ///  7) impl пакеттин ичине PersonServiceImpl, AnimalServiceImpl деген класстарды тузунуз, бул класстар GenericService интерфейсин ишке ашырат .
        ///  9) Main класста бардык методдорду чакырып иштетиниз.

        GenericService<Person> personGenericService = new PersonServiceImpl();
        GenericService<Animal> animalGenericService = new AnimalServiceImpl();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("""
                    \n=== MENU ===
                    1. Add people
                    2. Add animals
                    3. Show all people
                    4. Show all animals
                    5. Find person by ID
                    6. Find animal by ID
                    7. Sort people by name
                    8. Filter animals by gender
                    9. Clear all people
                    10. Clear all animals
                    0. Exit
                    """);

            System.out.print("Choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    personGenericService.add(Arrays.asList(
                            new Person(1L, "Ali", 25, Gender.FEMALE),
                            new Person(2L, "Bob", 30, Gender.MALE),
                            new Person(3L, "Beka", 20, Gender.MALE)
                    ));
                    System.out.println("✅ People added!");
                }
                case 2 -> {
                    animalGenericService.add(Arrays.asList(
                            new Animal(1L, "Dog", 5, Gender.MALE),
                            new Animal(2L, "Cat", 3, Gender.FEMALE),
                            new Animal(3L, "Parrot", 2, Gender.MALE)
                    ));
                    System.out.println("✅ Animals added!");
                }
                case 3 -> personGenericService.getAll().forEach(System.out::println);
                case 4 -> animalGenericService.getAll().forEach(System.out::println);
                case 5 -> {
                    System.out.print("Enter ID: ");
                    long id = sc.nextLong();
                    System.out.println(personGenericService.getById(id));
                }
                case 6 -> {
                    System.out.print("Enter ID: ");
                    long id = sc.nextLong();
                    System.out.println(animalGenericService.getById(id));
                }
                case 7 -> {
                    System.out.print("1 - Ascending, 2 - Descending: ");
                    int option = sc.nextInt();
                    personGenericService.sortByName(option).forEach(System.out::println);
                }
                case 8 -> {
                    System.out.print("1 - FEMALE, 2 - MALE: ");
                    int option = sc.nextInt();
                    animalGenericService.filterByGender(option).forEach(System.out::println);
                }
                case 9 -> {
                    personGenericService.clear();
                    System.out.println("People list cleared!");
                }
                case 10 -> {
                    animalGenericService.clear();
                    System.out.println("Animal list cleared!");
                }
                case 0 -> {
                    System.out.println("👋 Exiting...");
                    return;
                }
                default -> System.out.println("❌ Invalid choice!");
            }
        }
    }
}