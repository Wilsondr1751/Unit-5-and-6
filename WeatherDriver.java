import java.io.FileNotFoundException;

public class WeatherDriver {

    public static void main(String[] args) {
        System.out.println("Starting simulation");
        String fileName = "weather.txt";

        try {
            // Create WeatherReport objects
            WeatherReport wr1 = new WeatherReport(fileName);
            WeatherReport wr2 = new WeatherReport(fileName);

            // Testing computeByList and computeByTree
            System.out.println("Testing computeByList() for wr1:");
            long start = System.nanoTime();
            System.out.println(wr1.computeByList());
            long end = System.nanoTime();
            System.out.println("Time for computeByList: " + (end - start) + " ns");

            System.out.println("Testing computeByTree() for wr1:");
            start = System.nanoTime();
            System.out.println(wr1.computeByTree());
            end = System.nanoTime();
            System.out.println("Time for computeByTree: " + (end - start) + " ns");

            // You can repeat for wr2, or different file-based tests, if needed.
            System.out.println("Testing computeByList() for wr2:");
            start = System.nanoTime();
            System.out.println(wr2.computeByList());
            end = System.nanoTime();
            System.out.println("Time for computeByList: " + (end - start) + " ns");

            System.out.println("Testing computeByTree() for wr2:");
            start = System.nanoTime();
            System.out.println(wr2.computeByTree());
            end = System.nanoTime();
            System.out.println("Time for computeByTree: " + (end - start) + " ns");

        } catch (FileNotFoundException e) {
            System.out.println("Can't find file " + fileName);
        }

        System.out.println("Finished simulation");
    }
}
