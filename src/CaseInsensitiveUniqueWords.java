import java.util.HashSet;
import java.util.Set;

public class CaseInsensitiveUniqueWords {

    public static void main(String[] args) {

        String sentence = "Apple banana apple ORANGE Banana";

        String[] words = sentence.split(" ");

        Set<String> uniqueWords = new HashSet<>();

        for (String word : words) {
            uniqueWords.add(word.toLowerCase());
        }

        System.out.println("Unique words (case insensitive): " + uniqueWords);
    }
}
