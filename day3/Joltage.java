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
        int maxJoltage = joltage.getMaxJoltageForTwo(inputStrings);

        long maxJoltageTwelve = joltage.getMaxJoltageForTwelve(inputStrings);

        System.out.println(maxJoltage);
        System.out.println(maxJoltageTwelve);
    }

    private int getMaxJoltageForTwo(List<String> inputStrings) {
        int maxJoltage = 0;
        for (String input : inputStrings) {
            maxJoltage += Integer.parseInt(getMaxJoltageString(input, 2));
        }
        return maxJoltage;
    }

    private long getMaxJoltageForTwelve(List<String> inputStrings) {
        long maxJoltage = 0;
        for (String input : inputStrings) {
            maxJoltage += Long.parseLong(getMaxJoltageString(input, 12));
        }
        return maxJoltage;
    }

    private String getMaxJoltageString(String input, int digitCount) {
        if (digitCount == 0) {
            return "";
        }
        if (input.length() == digitCount) {
            return input;
        }
        String stringToCheck = input.substring(0, input.length() - digitCount + 1);
        Set<String> digitSet = Arrays.stream(stringToCheck.split("")).collect(Collectors.toSet());
        StringBuilder sb = new StringBuilder();
        digitSet.forEach(digit -> sb.append(digit));
        String condensedString = sb.toString();
        String maxDigit = condensedString.substring(condensedString.length() - 1);

        return maxDigit + getMaxJoltageString(input.substring(input.indexOf(maxDigit) + 1), digitCount - 1);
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
