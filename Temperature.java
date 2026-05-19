public class Temperature {
    private String city;
    private String state;
    private int lowTemp;
    private int highTemp;

    // Constructor for a Temperature object
    public Temperature(String city, String state, int lowTemp, int highTemp) {
        this.city = city;
        this.state = state;
        this.lowTemp = lowTemp;
        this.highTemp = highTemp;
    }

    // Getter methods for attributes
    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public int getLow() {
        return lowTemp;
    }

    public int getHigh() {
        return highTemp;
    }

    // Method to calculate the differential (positive difference between high and low)
    public int differential() {
        return Math.abs(highTemp - lowTemp);
    }
}