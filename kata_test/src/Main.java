import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner textScanner = new Scanner(System.in);
        System.out.println(textModifier(textScanner.nextLine()));


    }

    public static String textModifier(String text){

        Scenariy scenariy = Scenariy.A;
        while (true) {
            StringBuilder newText = new StringBuilder();
            char[] textChar = text.toCharArray();
            switch (scenariy) {
                case A -> {
                    boolean firstSpace = false;
                    for (char word : textChar) {
                        if (word != ' '){
                            newText.append(word);
                            firstSpace = false;
                        } else if (!firstSpace) {
                            newText.append(word);
                            firstSpace = true;
                        }
                    }
                    scenariy = Scenariy.B;
                    text = newText.toString();

                }
                case B -> {
                    for (int i = 0; i < textChar.length;){
                        if (textChar[0] =='-') {
                            textChar[0] = '1';
                            i++;
                            continue;
                        }
                        try {
                            if (textChar[i + 1] == '-') {
                                newText.append(textChar[i + 2]);
                                newText.append(textChar[i]);
                                i += 3;
                                continue;
                            }
                        }
                        catch(ArrayIndexOutOfBoundsException e){
                            if (textChar[i] != '-') newText.append(textChar[i]);
                            text = newText.toString();
                            scenariy = Scenariy.C;
                            break;
                        }
                        newText.append(textChar[i]);
                        i++;
                    }

                }
                case C -> {
                    text = text.replace('+', '!');
                    scenariy = Scenariy.D;

                }
                case D -> {
                    int count = 0;
                    for (char word : textChar){
                        if (Character.isDigit(word)){
                           count += Character.getNumericValue(word);
                        }else{
                            newText.append(word);
                        }
                    }
                    if(!newText.isEmpty()){
                        if (count != 0) newText.append(" ").append(count);
                    }else newText.append(count);

                    return newText.toString();
                }
            }
        }
    }
}