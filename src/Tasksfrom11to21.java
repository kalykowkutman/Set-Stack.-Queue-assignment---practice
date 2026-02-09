import java.util.ArrayDeque;
import java.util.Deque;

    public class Tasksfrom11to21 {

        // --- for task scheduler ---
        static Deque<String> taskQueue = new ArrayDeque<>();

        public static void main(String[] args) {

            // 11. Basic Offer / Peek / Poll (queue)
            System.out.println("1. Offer / Peek / Poll");
            ArrayDeque<Integer> queue = new ArrayDeque<>();

            queue.offer(10);
            queue.offer(20);
            queue.offer(30);

            System.out.println("Peek: " + queue.peek()); // first element

            while (!queue.isEmpty()) {
                System.out.println("Poll: " + queue.poll());
            }
            System.out.println();

            // 12. Stack Behavior (push / pop)
            System.out.println("2. Stack Behavior");
            ArrayDeque<String> stack = new ArrayDeque<>();

            stack.push("A");
            stack.push("B");
            stack.push("C");

            while (!stack.isEmpty()) {
                System.out.println("Pop: " + stack.pop());
            }
            System.out.println();

            // 13. Add First / Last
            System.out.println("3. Add First / Last");
            ArrayDeque<Integer> deque1 = new ArrayDeque<>();

            deque1.addFirst(2);
            deque1.addFirst(1);
            deque1.addLast(3);
            deque1.addLast(4);

            for (int n : deque1) {
                System.out.print(n + " ");
            }
            System.out.println("\n");

            // 14. Offer First / Last (return boolean)
            System.out.println("4. Offer First / Last");
            ArrayDeque<Integer> deque2 = new ArrayDeque<>();

            System.out.println(deque2.offerFirst(10)); // true
            System.out.println(deque2.offerLast(20));  // true
            System.out.println(deque2);
            System.out.println();

            // 15. Peek Variants
            System.out.println("5. Peek Variants");
            ArrayDeque<String> deque3 = new ArrayDeque<>();

            deque3.add("one");
            deque3.add("two");
            deque3.add("three");

            System.out.println(deque3.peek());       // first
            System.out.println(deque3.peekFirst());  // first
            System.out.println(deque3.peekLast());   // last

            deque3.clear();
            System.out.println(deque3.peek()); // null
            System.out.println();

            // 16. Poll Variants
            System.out.println("6. Poll Variants");
            ArrayDeque<Integer> deque4 = new ArrayDeque<>();

            deque4.add(1);
            deque4.add(2);
            deque4.add(3);

            System.out.println(deque4.poll());      // first
            System.out.println(deque4.pollFirst()); // first
            System.out.println(deque4.pollLast());  // last
            System.out.println();

            //17. Remove First / Last Occurrence
            System.out.println("7. Remove First / Last Occurrence");
            ArrayDeque<String> deque5 = new ArrayDeque<>();

            deque5.add("a");
            deque5.add("b");
            deque5.add("c");
            deque5.add("b");
            deque5.add("a");

            deque5.removeFirstOccurrence("b");
            System.out.println(deque5);

            deque5.removeLastOccurrence("a");
            System.out.println(deque5);
            System.out.println();

            // 18. IsEmpty & Size
            System.out.println("8. IsEmpty & Size");
            ArrayDeque<Integer> deque6 = new ArrayDeque<>();

            System.out.println(deque6.size() + " " + deque6.isEmpty());
            deque6.add(5);
            System.out.println(deque6.size() + " " + deque6.isEmpty());
            deque6.remove();
            System.out.println(deque6.size() + " " + deque6.isEmpty());
            System.out.println();

            // 19. Clear Deque
            System.out.println("9. Clear Deque");
            ArrayDeque<Integer> deque7 = new ArrayDeque<>();

            deque7.add(1);
            deque7.add(2);
            deque7.clear();

            System.out.println(deque7.peek()); // null
            System.out.println(deque7.isEmpty());
            System.out.println();

            // 20. Palindrome Check
            System.out.println("10. Palindrome Check");
            String word = "level";
            System.out.println(isPalindrome(word));
            System.out.println();

            // 21. Task Scheduler
            System.out.println("11. Task Scheduler");
            addTask("Email", false);
            addTask("Fix bug", true);
            addTask("Meeting", false);

            processTask();
            processTask();
            processTask();
        }

        // check palindrome using deque
        static boolean isPalindrome(String text) {
            Deque<Character> deque = new ArrayDeque<>();

            for (char c : text.toCharArray()) {
                deque.addLast(c);
            }

            while (deque.size() > 1) {
                if (deque.pollFirst() != deque.pollLast()) {
                    return false;
                }
            }
            return true;
        }

        // add task (high priority -> front)
        static void addTask(String task, boolean highPriority) {
            if (highPriority) {
                taskQueue.addFirst(task);
            } else {
                taskQueue.addLast(task);
            }
            System.out.println("Added: " + task);
        }

        // process task from front
        static void processTask() {
            if (taskQueue.isEmpty()) {
                System.out.println("No tasks");
            } else {
                System.out.println("Processing: " + taskQueue.pollFirst());
            }
        }
    }

