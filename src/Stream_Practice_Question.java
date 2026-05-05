import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Stream_Practice_Question {
    public static void main(String[] args) {
        // Question no. 1;
//        List<String> list = Arrays.asList("Sami", "Hammad", "Saif", "Taha", "Sarah", "Ahmed");
//        List<String> res = list.stream().filter(x -> x.startsWith("S")).toList();
//        System.out.println(res);

        // Question no. 2;
//        List<String> languageList = Arrays.asList("java", "streams", "lambda");
//        List<String> res = languageList.stream().map(String::toUpperCase).toList();
//        System.out.println(res);

        // Question no. 3;
//        List<Integer> list = Arrays.asList(10, 15, 22, 35, 40, 55);
//        List<Integer> res = list.stream().filter(x -> x % 2 == 0).toList();
//        System.out.println(res);

        // Question no. 4;
//        List<Integer> list = Arrays.asList(5, 10, 15, 20);
//        int res = list.stream().mapToInt(Integer::intValue).sum();
//        System.out.println(res);

        // Question no. 5;
//        List<String> names = Arrays.asList("Hammad", "Ahmed", "Hasnain", "Taha", "Abdullah");
//        List<String> filteredName = names.stream().filter(x -> x.length() > 5).toList();
//        System.out.println(filteredName);
//        System.out.println(filteredName.size());

        // Question no. 6;
//        List<Integer> number = Arrays.asList(5, 2, 8, 1, 9, 4);
//        List<Integer> sorted = number.stream().sorted().toList();
//        System.out.println(sorted);

        // Question no. 7;
//        List<Integer> number = Arrays.asList(12, 45, 78, 23, 89, 56);
//        OptionalInt num = number.stream().mapToInt(Integer::intValue).max();
//        if(num.isPresent()){
//            System.out.println("Number is Present " + num.getAsInt());
//        }else{
//            System.out.println("List is Empty!");
//        }

        // Question no. 8;
//        List<Integer> number = Arrays.asList(10, 20, 30, 20, 10, 40, 50);
//        List<Integer> res = number.stream().distinct().toList();
//        System.out.println(res);

        // Question no. 9;
//        List<String> fruitNames = Arrays.asList("apple", "banana", "apple", "orange", "banana", "apple");
//        Map<String, Long> res = fruitNames.stream().collect(Collectors.groupingBy(fruit -> fruit, Collectors.counting()));
//        System.out.println(res);

//        String str = "Hello World";
//        System.out.println(str.chars().filter(x -> x == 'l').count());

//        List<String> name = Arrays.asList("Hammad", "Ali", "Ahmed", "Hasnain", "Taha");
//        Stream<String> stream = name.stream().filter(a -> {
//            System.out.println("Filtering name: " + a);
//            return a.length() > 3;
//        });
//        System.out.println("Before Terminal Operation:");
//        List<String> res = stream.toList();
//        System.out.println("After Terminal Operation:");
//        System.out.println(res);

        //Parallel Stream

//        long startTime = System.currentTimeMillis();
//        List<Integer> list = Stream.iterate(1, x -> x + 1).limit(20000).toList();
//        List<Integer> factorial = list.stream().map(x -> factorial(x)).toList();
//        long endTime = System.currentTimeMillis();
//        System.out.println("Time Taking: " + (endTime - startTime) + " ms");
//
//        startTime = System.currentTimeMillis();
//        list.parallelStream().map(Stream_Practice_Question::factorial).toList();
//        endTime = System.currentTimeMillis();
//        System.out.println("Time Taking: " + (endTime - startTime) + " ms");

        List<String> str = Arrays.asList("hello World", "hammad");
        System.out.println(str.stream().flatMap(x -> Arrays.stream(x.split(" "))).map(String::toUpperCase).toList());



    }

//    private static int factorial(int n){
//        int res = 1;
//        for (int i = 2; i <= n; i++){
//            res *= i;
//        }
//        return res;
//    }
}
