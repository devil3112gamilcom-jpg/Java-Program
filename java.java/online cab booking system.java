import java.util.Scanner;

// Custom Exceptions
class InvalidDistanceException extends Exception {
    public InvalidDistanceException(String msg) {
        super(msg);
    }
}

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String msg) {
        super(msg);
    }
}

class CabNotAvailableException extends Exception {
    public CabNotAvailableException(String msg) {
        super(msg);
    }
}

class CabBookingSystem {

    static void bookCab(double distance, double balance, double costPerKm, boolean available)
            throws InvalidDistanceException, InsufficientBalanceException, CabNotAvailableException {

        if (distance < 2) {
            throw new InvalidDistanceException("Distance must be at least 2 km");
        }

        double fare = distance * costPerKm;

        if (balance < fare) {
            throw new InsufficientBalanceException("Insufficient balance. Fare is " + fare);
        }

        if (!available) {
            throw new CabNotAvailableException("Cab not available");
        }

        System.out.println("✅ Cab Booked Successfully!");
        System.out.println("Total Fare: " + fare);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter distance (km): ");
            double distance = sc.nextDouble();

            System.out.print("Enter wallet balance: ");
            double balance = sc.nextDouble();

            System.out.print("Enter cost per km: ");
            double cost = sc.nextDouble();

            System.out.print("Is cab available (true/false): ");
            boolean available = sc.nextBoolean();

            bookCab(distance, balance, cost, available);

        } catch (InvalidDistanceException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (InsufficientBalanceException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (CabNotAvailableException e) {
            System.out.println("Error: " + e.getMessage());

        } catch (Exception e) {
            System.out.println("Invalid input!");
        }

        sc.close();
    }
}