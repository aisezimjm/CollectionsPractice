import java.util.HashSet;
import java.util.Set;

public class DeduplicateWords {

    public static void main(String[] args) {

        String sentence = "apple banana apple orange banana";

        String[] words = sentence.split(" ");

        Set<String> uniqueWords = new HashSet<>();

        for (String word : words) {
            uniqueWords.add(word);
        }

        System.out.println("Unique words: " + uniqueWords);
    }
}
