import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

public class Homework {

    public static void main(String[] args) {
        Homework homework = new Homework();

        List<String> mathProblems = homework.readInputFile();

        String[][] operations = homework.convertToOperations(mathProblems);
        String[][] operations2 = homework.convertToOperations2(mathProblems);
        long total = homework.calculateTotal(operations);
        long total2 = homework.calculateTotal(operations2);
        System.out.println(total);
        System.out.println(total2);
        
    }

    private String[][] convertToOperations(List<String> inputStrings) {
        String[][] operations = new String[1000][inputStrings.size()];
        for (int i = 0; i < inputStrings.size(); i++) {
            String input = inputStrings.get(i);
            String[] numbers = input.trim().split(" +");
            for (int j = 0; j < numbers.length; j++) {
                operations[j][i] = numbers[j];
            }
            
        }
        return operations;
    } 

    private String[][] convertToOperations2(List<String> inputStrings) {
        List<Integer> splitIndexes = getSplitIndexes(inputStrings);
        String[][] operations = new String[1000][inputStrings.size()];
        for (String[] array : operations) {
            Arrays.fill(array, "");
        }
        int begin = 0;
        for (int i = 0; i < splitIndexes.size() + 1; i++) {

            for (int j = 0; j < inputStrings.size(); j++) {
                int end;
                String inputString = inputStrings.get(j);
                
                if (i > splitIndexes.size() - 1) {
                    end = inputString.length();
                } else {
                    end = splitIndexes.get(i);
                }       
                
                for (int k = begin; k < end; k++) {
                    String numToAdd = inputString.substring(k, k + 1);
                    if (numToAdd.equals("+") || numToAdd.equals("*")) {
                        operations[i][4] = numToAdd;
                        begin = end + 1;
                        break;
                    }
                    operations[i][k - begin] += numToAdd;
                }
            }
            
        }
        return operations;
    }

    private List<Integer> getSplitIndexes(List<String> inputStrings) {
        List<List<Integer>> emptyIndexes = new ArrayList<>();
        for (String input : inputStrings) {
            String[] inputToArray = input.split("");
            List<Integer> splitIndex = new ArrayList<>();

            for (int i = 0; i < inputToArray.length; i++) {
                if (inputToArray[i].trim().isEmpty()) {
                    splitIndex.add(i);
                }
            }
            emptyIndexes.add(splitIndex);
            
        }
        return getZeroIndexes(emptyIndexes);
    }

    private List<Integer> getZeroIndexes(List<List<Integer>> emptyIndexes) {
        // use the first list to compare to everything else
        List<Integer> firstList = emptyIndexes.get(0);
        emptyIndexes.remove(0);

        emptyIndexes.remove(emptyIndexes.size() - 1);

        List<Integer> zeroIndexes = new ArrayList<>();

        for (List<Integer> remainingEntries : emptyIndexes) {
            zeroIndexes = firstList.stream().filter(remainingEntries::contains).collect(Collectors.toList());
            System.out.println("Break");
        }

        return zeroIndexes;
    }

    private long calculateTotal(String[][] operations) {
        long total = 0;
        for (String[] operation : operations) {
            if (operation[operation.length - 1].equals("+")) {
                long localTotal = 0;
                for (int i = 0; i < operation.length - 1; i++) {
                    int amountToAdd;

                    if (operation[i].trim().isEmpty()) {
                        amountToAdd = 0;
                    } else {
                        amountToAdd = Integer.parseInt(operation[i].trim());
                    }
                    localTotal += amountToAdd;
                }
                total += localTotal;
            } else {
                long localTotal = 1;
                for (int i = 0; i < operation.length - 1; i++) {

                    int amountToMultiply;

                    if (operation[i].trim().isEmpty()) {
                        amountToMultiply = 1;
                    } else {
                        amountToMultiply = Integer.parseInt(operation[i].trim());
                    }
                    localTotal *= amountToMultiply;
                }
                total += localTotal;
            }
        }

        return total;
    }

    private List<String> readInputFile() {
        List<String> lines = new ArrayList<>();
        try {
            File file = new File("day6/input.txt");
            System.out.println(file.exists());
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                lines.add(scanner.nextLine());
            }
            scanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("Exception occurred");
        } 
        return lines;
    }
    
}
