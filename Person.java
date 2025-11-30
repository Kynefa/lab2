import java.util.Objects;

public class Person {
    private String lastName;
    private String firstName;
    private int age;

    public Person(String lastName, String firstName, int age) {// Конструктор класу створює новий об’єкт Person з заданими параметрами
        this.lastName = lastName;
        this.firstName = firstName;
        this.age = age;
    }

    public String getLastName() { return lastName; } // Геттери які дозволяють отримати значення полів ззовні класу
    public String getFirstName() { return firstName; }
    public int getAge() { return age; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true; // Якщо порівнюємо об’єкт із самим собою – повертаємо true
        if (o == null || getClass() != o.getClass()) return false;// Якщо об’єкт null або не того ж класу – false
        Person person = (Person) o; // Приводимо Object до типу Person
        return age == person.age && // Порівнюємо всі поля: вік, прізвище та ім’я
               Objects.equals(lastName, person.lastName) &&
               Objects.equals(firstName, person.firstName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(lastName, firstName, age);
    }
}
