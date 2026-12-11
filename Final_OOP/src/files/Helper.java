/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package files;

/**
 *
 * @author kenzyelsebaie
 */
// sealed class: private constructor so no objects, we only call Helper.Tokenizer
public class Helper {

    private Helper() {
    }

    // tokenizer is like explode the line, "Kenzy,1234" gives {"Kenzy", "1234"}
    public static String[] Tokenizer(String Line, char Separator) {
        String[] MyResult = new String[2]; // we only have 2 places (name and password / name and score)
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
        // the last word has no separator after it
        if (counter < 2) {
            MyResult[counter] = Word;
        }
        return MyResult;
    }
}
