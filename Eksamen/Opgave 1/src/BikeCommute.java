import java.util.Scanner;

public class BikeCommute {

    private String[] months = {
            "januar", "februar", "marts", "april", "maj", "juni",
            "juli", "august", "september", "oktober", "november", "december"
    };

    private int totalAmount = 0;
    private int totalRides = 0;
    private Scanner scanner = new Scanner(System.in);

    public void registerRides() {
        boolean running = true;

        while (running) {
            try {
                System.out.print("Indtast måned: ");
                String monthInput = scanner.nextLine().toLowerCase();

                int monthIndex = getMonthIndex(monthInput);

                System.out.print("Antal cykelture: ");

                int rides = Integer.parseInt(scanner.nextLine());


                int pricePerRide;

                if (isWinter(monthIndex)) {
                    pricePerRide = 15;
                } else {
                    pricePerRide = 10;
                }

                int amount = rides * pricePerRide;

                if (rides >= 20) {
                    amount = amount + 50;
                }

                totalAmount += amount;
                totalRides += rides;

                System.out.println("Klimarabat for " + monthInput + ": " + amount + "kr");

                System.out.print("Fortsæt registrering? (j/n): ");
                String choice = scanner.nextLine();

                if (choice.equalsIgnoreCase("n")) {
                    running = false;
                }

            } catch (NumberFormatException e) {
                System.out.println("Fejl: Antal ture skal være et tal.\n");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage() + "\n");
            }
        }

            showSummary();
    }

    private int getMonthIndex(String month) {
        for (int i = 0; i < months.length; i++) {
            if (months[i].equals(month)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Fejl: Ugyldig måned.");
    }

    private boolean isWinter(int index) {
        return index == 10 || index == 11 || index == 0 || index == 1 || index == 2;
    }



        private void showSummary () {
            
            double totalCO2 = totalRides * 3;
            double trees = totalCO2 / 20;

            System.out.println("\nFlot arbejde! Du har sparet klimaet for " + totalCO2 + " kg CO2");
            System.out.println("Det svarer til ca. " + trees + " træer");
            System.out.println("Din klimarabat: " + totalAmount + " kr overføres til din Bankkonto");
        }
    }