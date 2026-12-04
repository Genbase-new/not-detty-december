import java.util.Arrays;
public class SplitWords {
public static void main(String[] args) {
        System.out.println(Arrays.toString(toSentences("I love programming")));
    }



    public static String[] toSentences(String texts) {
        int counter = 0;
        for (int index = 0; index < texts.length(); index++) {
            if (texts.charAt(index) == ' ') {
                counter++;
            }
        }
        String[] words = new String[counter + 1];

        String word = "";
        int indexx = 0;
        for (int count = 0; count < texts.length(); count++) {
            char letter= texts.charAt(count);
            if (letter == ' ') {
                words[indexx] = word;
                indexx++;
                word = "";
            } else {
                word = word + letter;
            }
        }
        words[indexx] = word;

        return words;
    }

   
}
