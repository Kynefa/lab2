import com.google.gson.Gson; // Підключаємо бібліотеку Gson

public class Main {
    public static void main(String[] args) {
        Gson gson = new Gson();

        // Створюємо об'єкт Person
        Person original = new Person("Соловйова", "Катерина", 19);

        // Виводимо оригінальний об'єкт
        System.out.println("Оригінальний б'єкт: " + original.getLastName() + " " +
                original.getFirstName() + " " + original.getAge());

        // Перетворюємо об'єкт у JSON
        String json = gson.toJson(original);
        System.out.println("JSON: " + json);

        // Перетворюємо JSON назад у об'єкт
        Person restored = gson.fromJson(json, Person.class);

        // Виводимо десеріалізований об'єкт і перевірку equals
        System.out.println("Об'єкт: " + restored.getLastName() + " " +
                restored.getFirstName() + " " + restored.getAge());
        System.out.println("Об'єкти рівні? " + original.equals(restored));

        // Змінюємо об'єкт, щоб він не був рівний
        restored = new Person("Соловйова", "Катерина", 20);
        System.out.println("Об'єкт після зміни віку: " + restored.getLastName() + " " +
                restored.getFirstName() + " " + restored.getAge());
        System.out.println("Об'єкти рівні після зміни віку? " + original.equals(restored));
    }
}
