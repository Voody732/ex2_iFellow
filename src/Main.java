import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        String word = "Hello";
        HashSet<Character> alreadyFound = new HashSet<>();
        HashSet<Character> printed = new HashSet<>();
        for (int i = 0; i < word.length(); i++) {
            char currentChar = word.charAt(i);
            if (alreadyFound.contains(currentChar)) {
                continue;
            }
            boolean isDuplicate = false;
            for (int j = i + 1; j < word.length(); j++) {
                if (currentChar == word.charAt(j)) {
                    isDuplicate = true;
                    break;
                }
            }
            if (isDuplicate && !printed.contains(currentChar)) {
                System.out.println("Повторяющийся символ: " + currentChar);
                printed.add(currentChar);
            }
            alreadyFound.add(currentChar);
        }
    }
}