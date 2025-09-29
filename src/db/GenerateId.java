package db;

public class GenerateId {
    private static Long idForPerson = 0L;
    private static Long idForAnimal = 0L;

    public static Long idGeneratorForPerson(){
        return ++idForPerson;
    }
    public static Long idGeneratorForAnimal(){
        return ++idForAnimal;
    }
}
