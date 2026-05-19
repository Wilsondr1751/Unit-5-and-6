import java.io.File;
import java.io.FileNotFoundException;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Scanner;
import java.util.TreeMap;

public class WeatherReport {

    private LinkedList<Temperature> temperatures;
    private String fileName; // Variable to store the file name

    // Constructor to initialize with hardcoded data or from file
    public WeatherReport(String fileName) throws FileNotFoundException {
        this.fileName = fileName;
        temperatures = new LinkedList<>();
        if (fileName == null || fileName.isEmpty()) {
            temperatures.add(new Temperature("Birmingham", "Alabama", 32, 46));
            temperatures.add(new Temperature("Huntsville", "Alabama", 31, 47));
            temperatures.add(new Temperature("Montgomery", "Alabama", 40, 55));
            temperatures.add(new Temperature("Tuscaloosa", "Alabama", 35, 50));
            temperatures.add(new Temperature("Mobile", "Alabama", 45, 60));
            temperatures.add(new Temperature("Auburn", "Alabama", 36, 49));
            temperatures.add(new Temperature("Decatur", "Alabama", 33, 44));
            temperatures.add(new Temperature("Dothan", "Alabama", 42, 58));
            temperatures.add(new Temperature("Gadsden", "Alabama", 30, 43));
            temperatures.add(new Temperature("Florence", "Alabama", 34, 48));
        } else {
            readFromFile(fileName);
        }
    }

    // Method to read data from file
    private void readFromFile(String fileName) throws FileNotFoundException {
        File file = new File(fileName);
        Scanner sc = new Scanner(file);
        sc.nextLine();

        while (sc.hasNextLine()) {
            String[] data = sc.nextLine().split(",");
            String city = data[1];
            String state = data[9];
            int low = Integer.parseInt(data[5]);
            int high = Integer.parseInt(data[6]);
            temperatures.add(new Temperature(city, state, low, high));
        }
        sc.close();
    }

    // Check if list is sorted by city
    public boolean isSortedByCity() {
        for (int i = 0; i < temperatures.size() - 1; i++) {
            if (temperatures.get(i).getCity().compareTo(temperatures.get(i + 1).getCity()) > 0) {
                return false;
            }
        }
        return true;
    }

    // Check if list is sorted by high temperature
    public boolean isSortedByHigh() {
        for (int i = 0; i < temperatures.size() - 1; i++) {
            if (temperatures.get(i).getHigh() > temperatures.get(i + 1).getHigh()) {
                return false;
            }
        }
        return true;
    }

    // Sort the list using Collections.sort() based on parameter
    public void sortWithCollections(String by) {
        if (by.equals("City")) {
            Collections.sort(temperatures, new SortByCity());
        } else if (by.equals("High")) {
            Collections.sort(temperatures, new SortByHigh());
        }
    }

    // Sort the list using custom merge sort based on parameter
    public void sortWithMerge(String by) {
        if (by.equals("City")) {
            mergeSortByCity(temperatures);
        } else if (by.equals("High")) {
            mergeSortByHigh(temperatures);
        }
    }

    // Merge sort for sorting by city
    private void mergeSortByCity(LinkedList<Temperature> list) {
        if (list.size() <= 1) return;

        int mid = list.size() / 2;
        LinkedList<Temperature> left = new LinkedList<>(list.subList(0, mid));
        LinkedList<Temperature> right = new LinkedList<>(list.subList(mid, list.size()));

        mergeSortByCity(left);
        mergeSortByCity(right);
        mergeCity(list, left, right);
    }

    private void mergeCity(LinkedList<Temperature> list, LinkedList<Temperature> left, LinkedList<Temperature> right) {
        list.clear();
        while (!left.isEmpty() && !right.isEmpty()) {
            if (left.getFirst().getCity().compareTo(right.getFirst().getCity()) <= 0) {
                list.add(left.removeFirst());
            } else {
                list.add(right.removeFirst());
            }
        }
        list.addAll(left);
        list.addAll(right);
    }

    // Merge sort for sorting by high temperature
    private void mergeSortByHigh(LinkedList<Temperature> list) {
        if (list.size() <= 1) return;

        int mid = list.size() / 2;
        LinkedList<Temperature> left = new LinkedList<>(list.subList(0, mid));
        LinkedList<Temperature> right = new LinkedList<>(list.subList(mid, list.size()));

        mergeSortByHigh(left);
        mergeSortByHigh(right);
        mergeHigh(list, left, right);
    }

    private void mergeHigh(LinkedList<Temperature> list, LinkedList<Temperature> left, LinkedList<Temperature> right) {
        list.clear();
        while (!left.isEmpty() && !right.isEmpty()) {
            if (left.getFirst().getHigh() <= right.getFirst().getHigh()) {
                list.add(left.removeFirst());
            } else {
                list.add(right.removeFirst());
            }
        }
        list.addAll(left);
        list.addAll(right);
    }

    // Method to compute statistic using a LinkedList (List-based approach)
    public LinkedList<String> computeByList() {
        LinkedList<String> result = new LinkedList<>();
        for (Temperature temp : temperatures) {
            result.add(temp.getCity() + ": " + temp.getLow());
        }
        return result;
    }

    // Method to compute statistic using a TreeMap (TreeMap-based approach)
    public TreeMap<String, Integer> computeByTree() {
        TreeMap<String, Integer> result = new TreeMap<>();
        for (Temperature temp : temperatures) {
            result.put(temp.getCity(), temp.getLow());
        }
        return result;
    }
}

// Comparator to sort by the city stored in a Temperature object
class SortByCity implements Comparator<Temperature> {
    public int compare(Temperature t1, Temperature t2) {
        return t1.getCity().compareTo(t2.getCity());
    }
}

// Comparator to sort by the high temperature stored in a Temperature object
class SortByHigh implements Comparator<Temperature> {
    public int compare(Temperature t1, Temperature t2) {
        return t1.getHigh() - t2.getHigh();
    }
}
