import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Password {

    public static void main(String[] args) {
        Password password = new Password();
        
        // read input file
        ArrayList<String> inputStrings = password.readInputFile();
        int result = password.getCombination(inputStrings);
        System.out.println(result);
    }

    private int getCombination(ArrayList<String> inputStrings) {
        int password = 0;
        int currentPosition = 50;

        for (String input : inputStrings) {

            int transformation = Integer.parseInt(input.substring(1));

            while (transformation >= 100) {
                transformation -= 100;
                password += 1;
            }
            
            if (input.startsWith("L")) {
                transformation *= -1;
            } 

            if (currentPosition + transformation > 99) {
                currentPosition = currentPosition + transformation - 100;
                password += 1;
            } else if (currentPosition + transformation < 0) {
                if (currentPosition == 0) {
                    password--;
                }
                currentPosition = 100 + transformation + currentPosition;
                password += 1;
            } else if (currentPosition + transformation == 0) {
                currentPosition = 0;
                password += 1;
            } else {
                currentPosition += transformation;
            }
        }
        return password;
    }

    private ArrayList<String> readInputFile() {
        ArrayList<String> inputStrings = new ArrayList<>();
        try {
            File file = new File("day1/input.txt");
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