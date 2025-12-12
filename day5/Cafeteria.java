import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Cafeteria {

    public static void main(String[] args) {
        List<String[]> freshIngredientIds = new ArrayList<>();
        List<String> availableIngredientIds = new ArrayList<>();

        Cafeteria cafeteria = new Cafeteria();
        cafeteria.populateIngredientLists(freshIngredientIds, availableIngredientIds);
        int freshAvailableIngredientCount = getFreshAvailableIngredients(freshIngredientIds, availableIngredientIds);
        System.out.println(freshAvailableIngredientCount);
    }

    private static int getFreshAvailableIngredients(List<String[]> freshIngredientIds, List<String> availableIngredientIds) {
        int freshIngredientCount = 0;
        available: for (String availableIngredient : availableIngredientIds) {
            Long availableIngredientLong = Long.parseLong(availableIngredient);
            for (String[] freshIngredientRange : freshIngredientIds) {
                Long minLong = Long.parseLong(freshIngredientRange[0]);
                Long maxLong = Long.parseLong(freshIngredientRange[1]);
                if (availableIngredientLong == minLong || (availableIngredientLong > minLong && availableIngredientLong <= maxLong)) {
                    freshIngredientCount++;
                    continue available;
                }
            }

        }
        
        return freshIngredientCount;
    }

    private void populateIngredientLists(List<String[]> freshIngredientIds, List<String> availableIngredientIds) {
        boolean populateAvailableIngredients = false;
        try {
            File file = new File("day5/input.txt");
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String nextLine = scanner.nextLine();
                if (nextLine.isEmpty()) {
                    populateAvailableIngredients = true;
                    continue;
                }
                if (populateAvailableIngredients) {
                    availableIngredientIds.add(nextLine);
                } else {
                    String[] range = nextLine.split("-");
                    freshIngredientIds.add(range);
                }
                
            }
            scanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("Exception occurred");
        } 
    }
    
}
