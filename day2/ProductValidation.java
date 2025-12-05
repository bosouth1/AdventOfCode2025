import java.io.File;
import java.io.FileNotFoundException;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ProductValidation {
    
    public static void main(String[] args) {
        ProductValidation productValidation = new ProductValidation();

        List<String> inputIds = productValidation.readInputFile();
        // for each input id, get the range
        // progress through the range and look for repeating patterns
        long invalidIdCount = productValidation.validateIds(inputIds);
        System.out.println(invalidIdCount);
    }

    private long validateIds(List<String> inputIds) {
        long invalidIdSum = 0;
        for (String idCombination : inputIds) {
            String[] idPair = idCombination.split("-");

            long id1 = Long.parseLong(idPair[0]);
            long id2 = Long.parseLong(idPair[1]);

            if (idPair[0].length() == idPair[1].length()) {
                // can't have patterns repeatead twice
                if (idPair[0].length() % 2 == 1) {
                    continue;
                }
            } else if (idPair[0].length() % 2 == 1) {
                // logic here to have the minimum of the second id
                id1 = (long) (Math.floorDiv(id2, (long) Math.pow(10, idPair[1].length() - 1)) * Math.pow(10, idPair[1].length() - 1));
                idPair[0] = Long.toString(id1);
            } else {
                // logic here to have the maximum of the first id
                id2 = (long) (Math.pow(10, idPair[0].length()) - 1);
                idPair[1] = Long.toString(id2);
            }

            // find all invalid ids
            int idLength = Long.toString(id1).length();
            String invalidPattern1 = idPair[0].substring(0, idLength / 2);
            String invalidPattern2 = idPair[1].substring(0, idLength / 2);

            long invalidPatternNum1 = Long.parseLong(invalidPattern1);
            long invalidPatternNum2 = Long.parseLong(invalidPattern2);

            //if invalidPatternNum1 < id1, continue to next iteration
            // if invalidPatternNum2 > id2, do not count. otherwise, count. In each case, stop iteration

            for (long l = invalidPatternNum1; l <= invalidPatternNum2; l++) {
                long repeatedPatternToLong = Long.parseLong(Long.toString(l).repeat(2));
                if (repeatedPatternToLong < id1) {
                    continue;
                }

                if (l == invalidPatternNum2 && repeatedPatternToLong > id2) {
                    break;
                }

                invalidIdSum += repeatedPatternToLong;
            }
            
        }

        return invalidIdSum;
    }

    private List<String> readInputFile() {
        String inputString = null;
        try {
            File file = new File("day2/input.txt");
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                inputString = scanner.nextLine();
            }
            scanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("Exception occurred");
        } 

        return Arrays.asList(inputString.split(","));
    }
}
