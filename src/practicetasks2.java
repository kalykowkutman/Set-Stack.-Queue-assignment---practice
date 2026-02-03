import java.util.*;

public class practicetasks2 {
    public static void main(String[] args) {

        //11
        System.out.println(---11--- );
        ArrayList<String> list1 = new ArrayList<>(List.of("Germany", "France", "Italy"));
        ArrayList<String> list2 = new ArrayList<>(List.of("Italy", "Spain", "Germany"));
                ArrayList<String> common = new ArrayList<>();

                for (String country : list1) {
                    if (list2.contains(country)) {
                        common.add(country);
                    }
                }

                System.out.println(common);
        System.out.println("---12---");

        //12
        ArrayList<String> names = new ArrayList<>(List.of("Anna", "Tom", "Alex", "Bob"));
        names.removeIf(name -> name.length() % 2 == 0);
        System.out.println(names);
        System.out.println("---13---");

        //13
         ArrayList<String> songs = new ArrayList<>(List.of("Hello", "Sky", "Yesterday"));

         String shortest = songs.get(0);

         for (String song : songs) {
             if (song.length() < shortest.length()) {
                 shortest = song;
             }
         }

         System.out.println(shortest);
        System.out.println("---14---");

         //14
        ArrayList<String> words = new ArrayList<>(List.of("apple", "banana"));

        for (int i = 0; i < words.size(); i++) {
            words.set(i, words.get(i).replaceAll("[AEIOUaeiou]", "™"));
        }

        System.out.println(words);
        System.out.println("---15---");

        //15
        ArrayList<Integer> numbers = new ArrayList<>(List.of(1,2,3,4,5,6));

        ArrayList<Integer> even = new ArrayList<>();
        ArrayList<Integer> odd = new ArrayList<>();

        for (int n : numbers) {
            if (n % 2 == 0) {
                even.add(n);
            } else {
                odd.add(n);
            }
        }

        System.out.println("Even: " + even);
        System.out.println("Odd: " + odd);
        System.out.println("---16---");

        //16
        ArrayList<String> days = new ArrayList<>(
                List.of("Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday")
        );

        Collections.rotate(days, 2);

        System.out.println(days);
        System.out.println("---17---");

        //17
        ArrayList<String> students = new ArrayList<>(
                Arrays.asList("Akylai", null, "Akhmed", null)
        );

        students.removeIf(Objects::isNull);

        System.out.println(students);
        System.out.println("---18---");

        //18
        ArrayList<String> movies = new ArrayList<>(
                List.of("Avatar", "Avengers", "Up", "Interstellar")
        );

        movies.sort(Comparator.comparingInt(String::length).reversed());

        System.out.println(movies.get(1));
        System.out.println("---19---");


        //19
        ArrayList<String> fruits = new ArrayList<>(List.of("Apple", "Kiwi", "Banana"));
        ArrayList<Integer> lengths = new ArrayList<>();
        for (String fruit : fruits) {
            lengths.add(fruit.length());
        }
        System.out.println(lengths);
        System.out.println("---20---");

        //20

        ArrayList<String> it = new ArrayList<>(List.of("Askar", "Ali"));
        ArrayList<String> hr = new ArrayList<>(List.of("Ermek", "'Emir"));

        ArrayList<ArrayList<String>> departments = new ArrayList<>();
        departments.add(it);
        departments.add(hr);

        for (ArrayList<String> dept : departments) {
            System.out.println(dept);
        }
    }
}

