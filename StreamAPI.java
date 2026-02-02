package New_feature;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class StreamAPI {
    public static void main(String[] args) {

        List<Integer> numbers = List.of(
                30,11,22,44,55,66,88,100,200,200
        );

        List<Integer> filteredData = numbers.stream()
                .filter(n -> n > 10)
                .map(n -> n+5)
                .sorted(Comparator.reverseOrder())
                .toList();

        System.out.println(filteredData);

        int sum = numbers.stream().reduce(0,Integer::sum);
        System.out.println("Sum: "+sum);
//        System.out.println(numbers.stream()
//                        .filter(n -> n > 10)
//                        .map(n -> n+5)
//                        .sorted(Comparator.reverseOrder())
//                        .toList()
//        );

        numbers.stream()
                .filter(n -> n < 10 )
                .forEach(System.out::println);

        Optional<Integer> value = numbers.stream()
                .filter(n -> n == 7)
                .findFirst();
        System.out.println(value);

        List<Integer> removedDuplicate = numbers
                .stream()
                .distinct()
                .toList();
        System.out.println(removedDuplicate);

        Optional<Integer> max = numbers
                .stream()
                .distinct()
//                .max((a, b) -> Integer.max(a, b));
//                .max(Integer::max);
                .max(Comparator.naturalOrder());
        System.out.println("Max: " + max);

        boolean yes = numbers
                .stream()
                .anyMatch(n -> n == 22);
// .allMatch(n -> n == 22);
// .noneMatch(n -> n == 22);
        System.out.println(yes);

        List<String> names = List.of(
          "Edward Martin","Zhang Lurang","Sanyan","Gu WeiYi","Tian Mimi","Zhao Lusi","Chen FeiYi","Josh","Jake","Jungwon",
                "KimHorng","Kimleng"
        );
        List <String> filteredString = names.stream()
                .filter(str -> str.length() == 4)
                .map(String::toUpperCase)
                .toList();

        long count = names.stream()
                        .filter(str -> str.toLowerCase().startsWith("kim"))
                        .count();
        System.out.println("Filter data: "+filteredString);
        System.out.println("Count: "+count);




    }
}
