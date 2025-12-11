import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RollsOfPaper {

    public static void main(String[] args) {
        RollsOfPaper rollsOfPaper = new RollsOfPaper();

        List<String> inputStrings = rollsOfPaper.readInputFile();

        int getTotalAccessibleRolls = 0;
        boolean looping = true;
        while (looping) {
            int getAccessibleRolls = rollsOfPaper.getAccessibleRolls(inputStrings);
            if (getAccessibleRolls == 0) {
                looping = false;
            }
            System.out.println(getAccessibleRolls);
            getTotalAccessibleRolls += getAccessibleRolls;
        }
        
        System.out.println(getTotalAccessibleRolls);

    }

    private int getAccessibleRolls(List<String> inputStrings) {
        int accessibleRolls = 0;
        for (int i = 0; i < inputStrings.size(); i++) {
            String input = inputStrings.get(i);
            char[] inputToCharArray = input.toCharArray();
            for (int j = 0; j < inputToCharArray.length; j++) {
                if (inputToCharArray[j] == '@') {
                    List<Coordinate> coordinates = setCoordinates(input, inputStrings.size(), j, i);
                    boolean isRollAccessible = isRollAccessible(coordinates, inputStrings);
                    if (isRollAccessible) {
                        accessibleRolls++;
                        inputToCharArray[j] = 'x';
                        inputStrings.set(i, new String(inputToCharArray));
                    }
                }
            }
            inputStrings.set(i, inputStrings.get(i).replace("x", "."));
        }
        return accessibleRolls;
    }

    // treating it like a coordinate plane
    private boolean isRollAccessible(List<Coordinate> coordinates, List<String> inputStrings) {
        boolean isRollAccessible = false;
        int rolls = 0;
        for (Coordinate coordinate : coordinates) {
            char character = inputStrings.get(coordinate.getY()).charAt(coordinate.getX());
            if (character == 'x' || character == '@') {
                rolls++;
            }
        }

        if (rolls < 4) {
            isRollAccessible = true;
        }

        return isRollAccessible;
    }

    private List<Coordinate> setCoordinates(String inputString, int maxY, int x, int y) {
        List<Coordinate> coordinates = new ArrayList<>();
        if (y == 0) {
            if (x == 0) {
                coordinates.add(new Coordinate(1, 1));
                coordinates.add(new Coordinate(0, 1));
                coordinates.add(new Coordinate(1, 0));
            } else if (x == inputString.length() - 1) {
                coordinates.add(new Coordinate(x - 1, 0));
                coordinates.add(new Coordinate(x - 1, 1));
                coordinates.add(new Coordinate(x, 1));
            } else {
                coordinates.add(new Coordinate(x + 1, 0));
                coordinates.add(new Coordinate(x + 1, 1));
                coordinates.add(new Coordinate(x, 1));
                coordinates.add(new Coordinate(x - 1, 0));
                coordinates.add(new Coordinate(x - 1, 1));
            }
        } else if (y == maxY - 1) {
            if (x == 0) {
                coordinates.add(new Coordinate(0, y - 1));
                coordinates.add(new Coordinate(1, y));
                coordinates.add(new Coordinate(1, y - 1));
            } else if (x == inputString.length() - 1) {
                coordinates.add(new Coordinate(x, y - 1));
                coordinates.add(new Coordinate(x - 1, y));
                coordinates.add(new Coordinate(x - 1, y - 1));
            } else {
                coordinates.add(new Coordinate(x, y - 1));
                coordinates.add(new Coordinate(x + 1, y));
                coordinates.add(new Coordinate(x + 1, y - 1));
                coordinates.add(new Coordinate(x - 1, y));
                coordinates.add(new Coordinate(x - 1, y - 1));
            }
        } else {
            if (x == 0) {
                coordinates.add(new Coordinate(x, y - 1));
                coordinates.add(new Coordinate(x + 1, y - 1));
                coordinates.add(new Coordinate(x + 1, y));
                coordinates.add(new Coordinate(x + 1, y + 1));
                coordinates.add(new Coordinate(x, y + 1));
            } else if (x == inputString.length() - 1) {
                coordinates.add(new Coordinate(x, y - 1));
                coordinates.add(new Coordinate(x - 1, y - 1));
                coordinates.add(new Coordinate(x - 1, y));
                coordinates.add(new Coordinate(x - 1, y + 1));
                coordinates.add(new Coordinate(x, y + 1));
            } else {
                coordinates.add(new Coordinate(x, y - 1));
                coordinates.add(new Coordinate(x - 1, y - 1));
                coordinates.add(new Coordinate(x - 1, y));
                coordinates.add(new Coordinate(x - 1, y + 1));
                coordinates.add(new Coordinate(x + 1, y - 1));
                coordinates.add(new Coordinate(x + 1, y));
                coordinates.add(new Coordinate(x + 1, y + 1));
                coordinates.add(new Coordinate(x, y + 1));
            }
        }

        return coordinates;
    }

    class Coordinate {

        private int x;
        private int y;

        Coordinate(int x, int y) {
            this.x = x;
            this.y = y;
        }

        public int getX() {
            return this.x;
        }

        public void setX(int x) {
            this.x = x;
        }

        public int getY() {
            return this.y;
        }

        public void setY(int y) {
            this.y = y;
        }


    }

    private List<String> readInputFile() {
        List<String> inputStrings = new ArrayList<>();
        try {
            File file = new File("day4/input.txt");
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
