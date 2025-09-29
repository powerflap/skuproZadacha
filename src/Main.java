import java.util.*;
import java.util.stream.*;

class User {
    String name;
    int age;

    public User(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        User user = (User) obj;
        return age == user.age && Objects.equals(name, user.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    @Override
    public String toString() {
        return "User{name='" + name + "', age=" + age + "}";
    }
}

public class Main {

    public static List<User> getTop5Users(List<User> users) {
        return users.stream()
                .distinct()
                .sorted(Comparator.comparingInt(User::getAge).reversed()
                        .thenComparing(User::getName))
                .limit(5)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {
        List<User> users = Arrays.asList(
                new User("Alice", 30),
                new User("Bob", 25),
                new User("Alice", 30),
                new User("Charlie", 35),
                new User("David", 40),
                new User("Eve", 40),
                new User("Frank", 50),
                new User("Klava", 25)
        );


        List<User> top5Users = getTop5Users(users);

        top5Users.forEach(System.out::println);
    }
}
