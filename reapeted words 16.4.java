import java.util.*;

public class RepeatedWords {
    public static void main(String[] args) {
        String paragraph = "Java is powerful and Java is simple and Java is secure";

        paragraph = paragraph.toLowerCase().replaceAll("[^a-z ]", "");
        String[] words = paragraph.split("\\s+");

        HashMap<String, Integer> map = new HashMap<>();

        for (String word : words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        System.out.println("Repeated Words:");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " - " + entry.getValue());
            }
        }
    }
}
