import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class Streams {
    //            1) Дан список строк. Сформируйте такую версию списка, где не будет null, пустых строк и дубликатов.
//            [null, “”, “ABC”, “ABC”,”QQ”]  => [“ABC”,”QQ”]
    public void first(List<String> list) {
        List<String> list1 = new ArrayList<>();
        list1 = list.stream()
                .filter(s -> (s != null) && (!s.isEmpty()))
                .distinct()
                .collect(Collectors.toList());
        System.out.println(list1);
    }


    //            2) Дан список строк. Посчитайте количество разных букв во всех строках.
//
//[“ABC”,”CDE”, “EE”] => 5 (так как уникальные буквы это ABCDE)
    public void second(List<String> list) {
        List<String> list1 = new ArrayList<>();
        list1 = list.stream()
                .flatMap(s -> s.chars().mapToObj(c -> String.valueOf((char) c)))
                .distinct()
                .collect(Collectors.toList());

        System.out.println(list1.size());
    }


    //
//            3) Дан список строк. Верните самое длинное слово из списка.
//
//            [“ABC”,”CDEF”, “EE”] => “CDEF”
    public void third(List<String> list) {
        List<String> list1 = new ArrayList<>();
        list1 = list.stream()
                .sorted(Comparator.comparing(String::length).reversed())
                .collect(Collectors.toList());
        System.out.println(list1.get(0));

    }


//
// 4) Дан список чисел. Найдите в списке 3-е наибольшее число
//[5, 2, 10, 9, 4, 3, 10, 1, 13] => 10
//
    public void fourth(List<Integer> list) {
        List<Integer> list1 = new ArrayList<>();

        list1 = list.stream()
                .sorted(Comparator.reverseOrder())
                .toList();

        System.out.println(list1.get(2));

    }


//        5) Дан список объектов типа Сотрудник (имя, возраст, должность), необходимо получить список имен 3 самых старших сотрудников с должностью «Инженер», в порядке убывания возраста
//
    public void fifth(List<Employee> list) {
        List<Employee> list1 = new ArrayList<>();

        list1 = list.stream()
                .filter(emp -> emp.getPosition().equals("Инженер"))
                .sorted(Comparator.comparingInt(Employee::getAge).reversed())
                .toList();

        System.out.println(list1.get(0).getName());
        System.out.println(list1.get(1).getName());
        System.out.println(list1.get(2).getName());


    }


//6) Дан список объектов типа Сотрудник (имя, возраст, должность), посчитайте средний возраст сотрудников с должностью «Инженер»
//

    public void sixth(List<Employee> list) {
        OptionalDouble avgAge;

        avgAge = list.stream()
                .filter(emp -> emp.getPosition().equals("Инженер"))
                .mapToInt(Employee::getAge)
                .average();
        System.out.println(avgAge.getAsDouble());

    }


//            7) Дана строка, которая представляет собой предложение из нескольких слов. Необходимо получить Map, в которой ключом будет число, означающее длину слова,
//            а значение это список слов указанной длины. Пробелы и другие разделители необходимо убрать. Слова в разном регистре считаются одним и тем же словом.
//
//            “Мама мыла Окно, окно было довольно” => [4: мама, мыла, окно, было; 8: довольно]
//
    public void seventh(String s) {
        Map<Integer,List<String>> map = new HashMap<>();

        List<String> list = new ArrayList<>();
        list = Arrays.stream(s.split("[^А-Яа-яA-Za-z]+"))
                .filter(str -> !str.isEmpty())
                .map(str -> str.toLowerCase())
                .distinct()
                .toList();

        list.forEach(str -> {
            System.out.println(str);
            if (!map.containsKey(str.length())) {
                map.put(str.length(), new ArrayList<>());
            }
            map.get(str.length()).add(str);

        });

        System.out.println(map);
    }

//8) Дан список строк. Каждая строка содержит предложение. Верните список самых длинных слов.
//
//[“Мама мыла Окно, окно было довольно”, “кровать”] => [довольно]
//
//            (довольно – самое длинное слово и оно одно)
    public void eights (List<String> list) {
        List<String> list1 = new ArrayList<>();

        list1 = list.stream()
                .flatMap(str -> Arrays.stream(str.split("[^А-Яа-яA-Za-z]+")))
                .filter(word -> !word.isEmpty())
                .distinct()
                .collect(Collectors.groupingBy(String::length))
                .entrySet().stream()
                .max(Map.Entry.comparingByKey())
                .map(Map.Entry::getValue)
                .orElse(null);
        System.out.println(list1);
    }
}
