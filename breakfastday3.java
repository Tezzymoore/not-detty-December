import java.util.Arrays;

           public class breakfastday3 {

    public static String[] myWords(String sentence) {
        return sentence.split(" ");
    }

    public static void main(String[] args) {

        String sentence = "I love programming";

        String[] result = myWords(sentence);

        System.out.println(Arrays.toString(result));
    }
}