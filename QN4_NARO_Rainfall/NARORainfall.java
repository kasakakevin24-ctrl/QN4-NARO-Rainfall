public class NARORainfall {
    public static void main(String[] args) {
        // Create an array to store 30 days of rainfall data
        double[] rainfall = new double[30];
        
        double total = 0;
        int wetDays = 0;

        // Populate the array with simulated rainfall readings (0 to 50 mm)
        for (int i = 0; i < rainfall.length; i++) {
            // Generates a random decimal number and assigns it to the day
            rainfall[i] = Math.random() * 50; 
            
            // Add the current day's rainfall to the total accumulator
            total += rainfall[i];
            
            // Check if it is a wet day (greater than 30mm)
            if (rainfall[i] > 30) {
                wetDays++;
            }
        }

        // Calculate the average daily rainfall
        double average = total / rainfall.length;

        // Print the summary metrics rounded to two decimal places
        System.out.println("===== NARO RAINFALL MONITORING REPORT =====");
        System.out.printf("Total Monthly Rainfall: %.2f mm\n", total);
        System.out.printf("Average Daily Rainfall: %.2f mm\n", average);
        System.out.println("Total Number of Wet Days: " + wetDays);
        System.out.println("-------------------------------------------");

        // Classify the month using if-else-if logic
        if (total <= 300) {
            System.out.println("Month Classification: Dry");
        } else if (total > 300 && total < 600) {
            System.out.println("Month Classification: Normal");
        } else {
            System.out.println("Month Classification: Flood-risk");
        }
        System.out.println("===========================================");
    }
}