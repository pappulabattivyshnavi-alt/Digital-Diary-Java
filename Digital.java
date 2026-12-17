
import java.util.Scanner;

public class DigitalDiary {

    static String[] dates = new String[100];
    static String[] notes = new String[100];
    static int count = 0;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== DIGITAL DIARY =====");
            System.out.println("1. Write Diary Entry");
            System.out.println("2. View Diary Entries");
            System.out.println("3. Search Diary Entry");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    if (count < dates.length) {
                        System.out.print("Enter Date: ");
                        dates[count] = sc.nextLine();

                        System.out.print("Write Your Note: ");
                        notes[count] = sc.nextLine();

                        count++;
                        System.out.println("Diary Entry Saved Successfully!");
                    } else {
                        System.out.println("Diary is Full!");
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No Diary Entries Found!");
                    } else {
                        System.out.println("\nYour Diary Entries:");

                        for (int i = 0; i < count; i++) {
                            System.out.println("Date: " + dates[i]);
                            System.out.println("Note: " + notes[i]);
                            System.out.println("----------------------");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Date to Search: ");
                    String searchDate = sc.nextLine();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (dates[i].equalsIgnoreCase(searchDate)) {
                            System.out.println("Date: " + dates[i]);
                            System.out.println("Note: " + notes[i]);
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println("Diary Entry Not Found!");
                    }
                    break;

                case 4:
                    System.out.println("Thank You for Using Digital Diary!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);

        sc.close();
    }
}
