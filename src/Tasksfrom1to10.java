 import java.util.*;

    public class Tasksfrom1to10 {

        // 2. Check Membership
        public static boolean isAllowed(Set<String> allowedUsers, String name) {
            return allowedUsers.contains(name);
        }

        public static void main(String[] args) {

            // 1. Unique Integers
            System.out.println("1. Unique Integers");
            List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 4, 4, 4, 5);
            Set<Integer> uniqueNumbers = new HashSet<>(numbers);
            System.out.println(uniqueNumbers);
            System.out.println();

            // 2. Check Membership
            System.out.println("2. Check Membership");
            Set<String> allowedUsers = new HashSet<>();
            allowedUsers.add("Alice");
            allowedUsers.add("Bob");
            allowedUsers.add("Charlie");

            System.out.println(isAllowed(allowedUsers, "Bob"));     // true
            System.out.println(isAllowed(allowedUsers, "David"));  // false
            System.out.println();

            // 3. Set Size & Emptiness
            System.out.println("3. Set Size & Emptiness");
            Set<Integer> setNumbers = new HashSet<>();
            setNumbers.add(10);
            setNumbers.add(20);
            setNumbers.add(30);

            System.out.println("Size: " + setNumbers.size());
            setNumbers.clear();
            System.out.println("Is empty: " + setNumbers.isEmpty());
            System.out.println();

            // 4. Remove Elements
            System.out.println("4. Remove Elements");
            Set<String> names = new HashSet<>();
            names.add("Anna");
            names.add("John");
            names.add("Mike");
            names.add("Sara");
            names.add("Tom");

            boolean removed = names.remove("Mike");
            System.out.println("Removed successfully: " + removed);
            System.out.println("Remaining names: " + names);
            System.out.println();

            // 5. Bulk Add (addAll)
            System.out.println("5. Bulk Add (addAll)");
            Set<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3));
            Set<Integer> set2 = new HashSet<>(Arrays.asList(3, 4, 5));

            set1.addAll(set2);
            System.out.println(set1);
            System.out.println();

            // 6. Bulk Remove (removeAll)
            System.out.println("6. Bulk Remove (removeAll)");
            Set<Integer> setA = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
            Set<Integer> setB = new HashSet<>(Arrays.asList(3, 4));

            setA.removeAll(setB);
            System.out.println(setA);
            System.out.println();

            // 7. Retain Common (retainAll)
            System.out.println("7. Retain Common (retainAll)");
            Set<Integer> setX = new HashSet<>(Arrays.asList(1, 2, 3, 4));
            Set<Integer> setY = new HashSet<>(Arrays.asList(3, 4, 5));

            setX.retainAll(setY);
            System.out.println(setX);
            System.out.println();

            // 8. Contains All (containsAll)
            System.out.println("8. Contains All (containsAll)");
            Set<Integer> setC = new HashSet<>(Arrays.asList(1, 2, 3, 4));
            Set<Integer> setD = new HashSet<>(Arrays.asList(2, 3));

            if (setC.containsAll(setD)) {
                System.out.println("setC contains all elements of setD");
            } else {
                System.out.println("setC does NOT contain all elements of setD");
            }
            System.out.println();

            // 9. Deduplicate Words
            System.out.println("9. Deduplicate Words");
            String sentence = "java is easy and java is powerful";
            String[] words = sentence.split(" ");

            Set<String> uniqueWords = new HashSet<>(Arrays.asList(words));
            System.out.println(uniqueWords);
            System.out.println();

            // 10. Case-Insensitive Unique Words
            System.out.println("10. Case-Insensitive Unique Words");
            String[] mixedCaseWords = {"Apple", "apple", "APPLE", "Banana", "BANANA"};

            Set<String> caseInsensitiveSet = new HashSet<>();
            for (String word : mixedCaseWords) {
                caseInsensitiveSet.add(word.toLowerCase());
            }

            System.out.println(caseInsensitiveSet);
        }
    }

