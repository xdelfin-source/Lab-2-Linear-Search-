import java.util.Objects;

public class LibraryFinder {

    public static int findFirst(String[] titles, String target) {
        if (titles == null || titles.length == 0) {
            System.out.println("Array is null or empty");
            return -1;
        }

        System.out.println("Searching for: " + target);
        for (int index = 0; index < titles.length; index++) {
            System.out.println("Inspecting index " + index + ": " + titles[index]);

            if (Objects.equals(titles[index], target)) {
                System.out.println("Match found at index " + index);
                return index;
            }
        }

        System.out.println("No match found");
        return -1;
    }

    public static int countMatches(String[] titles, String target) {
        if (titles == null || titles.length == 0) {
            System.out.println("Array is null or empty");
            return 0;
        }

        System.out.println("Counting matches for: " + target);
        int count = 0;
        for (int index = 0; index < titles.length; index++) {
            System.out.println("Inspecting index " + index + ": " + titles[index]);

            if (Objects.equals(titles[index], target)) {
                count++;
                System.out.println("Match found at index " + index + " (count: " + count + ")");
            }
        }

        System.out.println("Total matches: " + count);
        return count;
    }

    public static void main(String[] args) {
        String[] titles = {"C", "Java", "DSA", "Java", "SQL"};

        System.out.println("=== Test 1: Target at first position (\"C\") ===");
        int result1 = findFirst(titles, "C");
        System.out.println("findFirst returned: " + result1);
        System.out.println();

        System.out.println("=== Test 2: Target at last position (\"SQL\") ===");
        int result2 = findFirst(titles, "SQL");
        System.out.println("findFirst returned: " + result2);
        System.out.println();

        System.out.println("=== Test 3: Target missing (\"Python\") ===");
        int result3 = findFirst(titles, "Python");
        System.out.println("findFirst returned: " + result3);
        System.out.println();

        System.out.println("=== Test 4: Repeated titles - countMatches for \"Java\" ===");
        int count = countMatches(titles, "Java");
        System.out.println("countMatches returned: " + count);
        System.out.println();

        System.out.println("=== Test 5: findFirst for \"Java\" (should return first occurrence) ===");
        int result5 = findFirst(titles, "Java");
        System.out.println("findFirst returned: " + result5);
    }
}