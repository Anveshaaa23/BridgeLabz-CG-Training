public class SmartThermostat {
    public static void main(String[] args) {

        char season = 'S';
        int temp = 26;
        String mode;
        int targetTemp;

        if (season == 'S') {
            if (temp > 28) {
                mode = "High Cool";
                targetTemp = 20;
            } else if (temp >= 23) {
                mode = "Eco Cool";
                targetTemp = 24;
            } else {
                mode = "Fan Only";
                targetTemp = temp;
            }
        } else if (season == 'W') {
            if (temp < 16) {
                mode = "High Heat";
                targetTemp = 24;
            } else if (temp <= 22) {
                mode = "Eco Heat";
                targetTemp = 20;
            } else {
                mode = "Fan Only";
                targetTemp = temp;
            }
        } else {
            System.out.println("Invalid Season");
            return;
        }

        System.out.println("Active Mode: " + mode);
        System.out.println("Recommended Target Temperature: " + targetTemp + " C");
    }
}