import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Integer> listOfNumbers = new ArrayList<>();

        Map<Integer, Integer> mapNumbers = new HashMap<>();
        Random random = new Random();

        for (int index = 0; index < 10; index++) {
            mapNumbers.put(index, 0);
        }


        for (int index = 0; index < 100; index++) {
            int randomValue = random.nextInt(10);
            listOfNumbers.add(randomValue);

        if (mapNumbers.containsKey(randomValue)) {
            int tempValueOfMap = mapNumbers.get(randomValue)+1;
            mapNumbers.put(randomValue,tempValueOfMap);
        }
        }

        System.out.println(listOfNumbers);
        System.out.println(mapNumbers);

    }
}