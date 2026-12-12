package files;

/**
 *
 * @author kenzyelsebaie
 */
public class Helper {

    private Helper() {
    }

    public static String[] Tokenizer(String Line, char Separator) {
        String[] MyResult = new String[2];
        int counter = 0;
        String Word = "";
        for (int i = 0; i < Line.length(); i++) {
            if (Line.charAt(i) != Separator) {
                Word += Line.charAt(i);
            } else {
                if (counter < 2) {
                    MyResult[counter] = Word;
                }
                Word = "";
                counter++;
            }
        }
        if (counter < 2) {
            MyResult[counter] = Word;
        }
        return MyResult;
    }
}
