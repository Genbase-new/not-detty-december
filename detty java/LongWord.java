public class LongWord{

    public static int wordCount(String sentence) {
        int longWord = 0;
        int noOfWords = 0;

        for (int index = 0; index < sentence.length(); index++) {
            char letter = sentence.charAt(index);
            if (letter == ' ') {
                if (noOfWords > 5) {
                    longWord++;
                }
                noOfWords = 0;
            } else {
                noOfWords++;
            }
        }
        if (noOfWords > 5) {
            longWord++;
        }

        return longWord;
    }

    public static void main(String[] args) {
        System.out.println(wordCount("I will be fine,i have to survive"));
    }
}
