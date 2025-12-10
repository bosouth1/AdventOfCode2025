import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

public class Joltage {
   
    public static void main(String[] args) {

        Joltage joltage = new Joltage();

        List<String> inputStrings = joltage.readInputFile();
        int maxJoltage = joltage.getMaxJoltage(inputStrings);

        System.out.println(maxJoltage);
    }

    private int getMaxJoltage(List<String> inputStrings) {
        int maxJoltage = 0;
        for (String input : inputStrings) {
            String maxDigit = getMaxDigit(input, true);
            String secondString = input.substring(input.indexOf(maxDigit) + 1);
            String secondDigit = getMaxDigit(secondString, false);
            maxJoltage += Integer.parseInt(maxDigit + secondDigit);
        }
        return maxJoltage;
    }

    private String getMaxDigit(String input, boolean firstDigit) {

        Set<String> digitSet = Arrays.stream(input.split("")).collect(Collectors.toSet());
        StringBuilder sb = new StringBuilder();
        digitSet.forEach(digit -> sb.append(digit));
        String condensedString = sb.toString();
        String maxDigit = condensedString.substring(condensedString.length() - 1);
        if (firstDigit && input.indexOf(maxDigit) == input.length() - 1) {
            maxDigit = condensedString.substring(condensedString.length() - 2, condensedString.length() - 1);
        }
        return maxDigit;
    } 

    private List<String> readInputFile() {
        List<String> inputStrings = new ArrayList<>();
        try {
            File file = new File("day3/input.txt");
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                inputStrings.add(scanner.nextLine());
            }
            scanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("Exception occurred");
        } 

        return inputStrings;
    }
}
