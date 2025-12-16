import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Cafeteria {

    public static void main(String[] args) {
        List<String[]> freshIngredientIds = new ArrayList<>();
        List<String> availableIngredientIds = new ArrayList<>();

        Cafeteria cafeteria = new Cafeteria();
        cafeteria.populateIngredientLists(freshIngredientIds, availableIngredientIds);
        int freshAvailableIngredientCount = cafeteria.getFreshAvailableIngredients(freshIngredientIds, availableIngredientIds);
        System.out.println(freshAvailableIngredientCount);
        long freshIngredientsCount = cafeteria.getNumOfFreshIngredients(freshIngredientIds);
        System.out.println(freshIngredientsCount);
    }

    private int getFreshAvailableIngredients(List<String[]> freshIngredientIds, List<String> availableIngredientIds) {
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

    private long getNumOfFreshIngredients(List<String[]> freshIngredientIds) {
        long freshIngredientCount = 0;
        Collections.sort(freshIngredientIds, new Comparator<String[]>() {
            public int compare(String[] strings, String[] otherStrings) {
                if (Long.parseLong(strings[0]) == Long.parseLong(otherStrings[0])) {
                    return 0;
                } else if (Long.parseLong(strings[0]) > Long.parseLong(otherStrings[0])) {
                    return 1;
                } else {
                    return -1;
                }
            }
        });
        long absoluteMin = 0;
        for (int i = 0; i < freshIngredientIds.size(); i++) {
            String[] freshIngredientRange = freshIngredientIds.get(i);
            long min = Long.parseLong(freshIngredientRange[0]);
            long max = Long.parseLong(freshIngredientRange[1]);

            if (absoluteMin >= max) {
                continue;
            } else if (absoluteMin >= min) {
                min = absoluteMin + 1;
            }

            freshIngredientCount += (max - min) + 1;
            absoluteMin = max;
            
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
