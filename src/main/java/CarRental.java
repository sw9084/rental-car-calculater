import java.util.Scanner;
public class CarRental {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter pickup date (Example, 2025-10-02):");
        String pickupDate = scanner.nextLine();
        System.out.println("Enter number of rental days:");
        int days = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Do you want an electronica toll tag ($3.95/day? (yes/no)");
        String tollTag = scanner.nextLine();
        System.out.println("Do you want GPS ($2.95/day? yes/no)");
        String GpsTag = scanner.nextLine();
        System.out.println("Do you want roads ide assistance($3.95/day? (yes/no)");
        String roadSideAssistance = scanner.nextLine();

        System.out.println("Enter your age");
        int age = scanner.nextInt();

        // Calculate and display
        double basicRate = 29.99;
        double tollRate =3.95;
        double gpsRate = 2.95;
        double roadsideRate = 3.96;

         double basicRental = days * basicRate;

         double optionsCost = 0;
         if (tollTag.equalsIgnoreCase("yes")) optionsCost += tollRate * days;
         if (GpsTag.equalsIgnoreCase("yes")) optionsCost += gpsRate * days;
         if (roadSideAssistance.equalsIgnoreCase("yes")) optionsCost += roadsideRate * days;

         double underageSurcharge = 0;
         if (age < 25)  underageSurcharge =  0.3 * basicRental;

         double totalCost = basicRental + optionsCost + underageSurcharge;

         //display result
        System.out.println("\n---Rental Summary ---");
        System.out.printf("Basic rental: $%.2f\n", basicRental);
        System.out.printf("options cost: $%.2f\n", optionsCost);
        System.out.printf("Underage surcharge: $%.2f\n", underageSurcharge);
        System.out.printf("Total cost: $%.2f\n", totalCost);
    }
}
