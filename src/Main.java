import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("------------------Задание 1------------------");
        List<String> list = Arrays.asList(null, "", "ABC", "ABC", "QQ");
        Streams streams = new Streams();
        streams.first(list);
        System.out.println("---------------------------------------------\n");

        System.out.println("------------------Задание 2------------------");
        list = Arrays.asList("ABC", "CDE", "EE");
        streams.second(list);
        System.out.println("---------------------------------------------\n");

        System.out.println("------------------Задание 3------------------");
        list = Arrays.asList("ABC", "CDEF", "EE");
        streams.third(list);
        System.out.println("---------------------------------------------\n");

        System.out.println("------------------Задание 4------------------");
        List<Integer> list2 = Arrays.asList(5, 2, 10, 9, 4, 3, 10, 1, 13);
        streams.fourth(list2);
        System.out.println("---------------------------------------------\n");

        System.out.println("------------------Задание 5------------------");
        Employee emp1 = new Employee("Иван", 21, "Рабочий");
        Employee emp2 = new Employee("Василий", 48, "Инженер");
        Employee emp3 = new Employee("Лариса", 34, "Инженер");
        Employee emp4 = new Employee("Сергей", 29, "Инженер");
        Employee emp5 = new Employee("Анна", 45, "Бухгалтер");
        Employee emp6 = new Employee("Константин", 22, "Инженер");
        List<Employee> empList = Arrays.asList(emp1, emp2, emp3, emp4, emp5, emp6);
        streams.fifth(empList);
        System.out.println("---------------------------------------------\n");

        System.out.println("------------------Задание 6------------------");
        streams.sixth(empList);
        System.out.println("---------------------------------------------\n");

        System.out.println("------------------Задание 7------------------");
        streams.seventh("Мама мыла Окно, окно было довольно и блестело");
        System.out.println("---------------------------------------------\n");


        System.out.println("------------------Задание 8------------------");
        streams.eights(List.of("Мама мыла Окно, окно было довольно и блестело", "кровать"));
        System.out.println("---------------------------------------------\n");
    }
}