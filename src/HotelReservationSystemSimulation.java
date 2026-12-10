/*
 * NAMES:
      CHARLS JOSHUA CONSOLACION
      ISAAC HEINRICH MACAPAGAL
      NATE DANNIEL PRE
      RAYNE CHRISTLER PULMANO
      ADRIEL AKIRA TANTAY
 * PROGRAMMING DATE: November 28, 2026
 * ACTIVITY NAME AND NUMBER: FINAL PROGRAMMING FINAL PROJECT

The simulation will only cover a period of 10 days. You can set the dates.
There are only 3 Room Types: Standard, Deluxe, and Suite. Standard: 15 Rooms @ ₱2,500/night, Deluxe: 10 Rooms @
₱4,000/night and Suite: 5 Rooms @ ₱8,000/night. Inventory: Total of 30 rooms. Each room has a unique Room Number (e.g.,
S101, D201, T301).
Charges: A fixed tax rate of 10% applies to the final bill (subtotal + service fee). A fixed service fee of ₱250 per booking (flat rate,
not per night).
Status: Each room can be either 'Available', 'Booked' (reserved), or 'Occupied' (checked-in).
Specific requirement for Array Implementation: Room Type and Catalog/inventory, Guest Reservations/Occupancy status
Processes
1. Main Menu
Input: User selects one of the following: 1. Check Room Availability, 2. Make New Reservation, 3. Check-In Guest, 4. Check-Out
Guest / Generate Bill.
Process: Display selected option and prompt for next input.
Output: Display menu options and the user's selected choice.
2. Check Room Availability
Input: Room Type (Standard, Deluxe, or Suite).
Process: Check all available rooms of the requested type and count how many rooms are marked as 'Available' or 'Booked' (but
not 'Occupied').
Output: Display a list showing: Room Type, Total Rooms, Available Rooms, and Price per Night.
3. Make New Reservation
Input: Input Guest Name, Room Type, Nights Booked.
Process: Check Availability: Find the first available room of the requested type (status must be 'Available'). Calculate reservation
fee (room rate only) and process payment. Update Status of specific room as 'Booked' and assign the Guest Name and details.
Output: Show Reservation Summary: Guest Name, Room Type, Room Number assigned and Total reservation fee.
4. Check-In Guest (walk-in)
Input: input Guest Name, Room type and number, and payment (room only)
Process: Verify room availability. Update room status to 'Occupied'.
Output: Display "Check-In Successful”, Guest [Name] is now occupying Room [Number].
5. Check-Out Guest / Generate Bill
Input: Input room number and payment
Process: Calculate Final Bill by adding Service Fee and tax. Process Payment & Change: Handle payment input and change
calculation. Update room status.

Output: Print a detailed Final Bill showing: Subtotal, Service Fee (₱250), Tax (10%), Total Amount Due, Amount Paid, Change
Due. Display "Check-Out Complete. Room [Number] is now available."
6. Payment
Input: Enter payment amount
Process: Simulate payment success/failure. Calculate change if overpaid.
Output: “Payment Successful!” or “Payment Failed” - “Transaction Confirmed” with details
*/

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;
import java.time.format.DateTimeFormatter;

public class HotelReservationSystemSimulation {
    static Scanner keyboard = new Scanner(System.in);
    static boolean running = true;
    static LocalDate day = LocalDate.now();
    static DateTimeFormatter format = DateTimeFormatter.ofPattern("MMM dd");

    static String[][] standardRooms = {
            {"S101", "Occupied", "", "", "", "", "", "", "", "", ""},
            {"S102", "Occupied", "", "", "", "", "", "", "", "", ""},
            {"S103", "Booked", "", "", "", "", "", "Booked", "", "", ""},
            {"S104", "Booked", "", "", "", "", "", "", "", "", ""},
            {"S105", "Booked", "", "", "", "", "", "", "Booked", "", ""},
            {"S106", "Occupied", "", "", "", "", "", "", "", "", ""},
            {"S107", "Occupied", "", "", "", "", "", "", "", "", ""},
            {"S108", "Booked", "", "", "", "", "", "Booked", "", "", ""},
            {"S109", "Booked", "", "", "", "", "", "", "", "", ""},
            {"S110", "Booked", "", "", "", "", "", "", "Booked", "", ""},
            {"S111", "Occupied", "", "", "", "", "", "", "", "", ""},
            {"S112", "Occupied", "", "", "", "", "", "", "", "", ""},
            {"S113", "Booked", "", "", "", "", "", "Booked", "", "", ""},
            {"S114", "Booked", "", "", "", "", "", "", "", "", ""},
            {"S115", "Booked", "", "", "", "", "", "", "Booked", "", ""}
    };

    static String[][] deluxeRooms = {
            {"D101", "Occupied", "", "", "", "", "", "", "", "", ""},
            {"D102", "Occupied", "", "", "", "", "", "", "", "", ""},
            {"D103", "", "", "", "", "", "", "Booked", "", "", ""},
            {"D104", "", "", "", "", "", "", "", "", "", ""},
            {"D105", "", "", "", "", "", "", "", "Booked", "", ""},
            {"D106", "", "", "", "", "", "", "", "", "", ""},
            {"D107", "", "", "", "", "", "", "", "", "", ""},
            {"D108", "", "", "", "", "Booked", "", "", "", "", ""},
            {"D109", "", "", "", "", "", "", "", "Booked", "", ""},
            {"D110", "", "", "", "", "", "", "", "", "", ""}
    };

    static String[][] suiteRooms = {
            {"T101", "", "", "", "", "", "", "", "", "", ""},
            {"T102", "", "", "", "", "", "", "", "", "", ""},
            {"T103", "", "", "", "", "", "", "", "", "", ""},
            {"T104", "", "", "", "", "", "", "", "", "", ""},
            {"T105", "", "", "Booked", "", "", "", "", "", "", ""}
    };

    static void main() {

        int choice, daysBooked;

        do {
            displayMenu();

            switch (choices("     Enter your Choice (0-4): ", 0, 4, "     That is not an option! Please Try Again!")) {
                case 1:
                    System.out.println();
                    switch (choices("     Which rooms would you like to check? (1: Standard, 2: Deluxe, 3: Suite): ", 1, 3, "     Please enter: 1 for Standard,2 for Deluxe,3 for Suite")) {
                        case 1:
                            displayRoomAvailability(standardRooms);
                            System.out.println("     room type: Standard\n" +
                                    "     total rooms:     15\n" +
                                    "     available rooms: " + countAvailable(standardRooms) + "\n" +
                                    "     price per night: ₱2,500/night");
                            break;
                        case 2:
                            displayRoomAvailability(deluxeRooms);
                            System.out.println("     room type: Deluxe\n" +
                                    "     total rooms:     10\n" +
                                    "     available rooms: " + countAvailable(deluxeRooms) + "\n" +
                                    "     price per night: ₱4,000/night");

                            break;
                        case 3:
                            displayRoomAvailability(suiteRooms);
                            System.out.println("     room type: Suite\n" +
                                    "     total rooms:     5\n" +
                                    "     available rooms: " + countAvailable(suiteRooms) + "\n" +
                                    "     price per night: ₱8,000/night");
                            break;
                    }
                    System.out.print("     press any key to continue, press '0' to end: ");
                    running = !keyboard.nextLine().equals("0");
                    break;
                case 2:
                    int indexAvailable;
                    System.out.println();
                    System.out.print("     Input Guest Name: ");
                    String guestName = keyboard.nextLine();
                    switch (choices("     Which room type would you like to book? (1: Standard, 2: Deluxe, 3: Suite): ", 1, 3, "     Please enter: 1 for Standard,2 for Deluxe,3 for Suite")) {
                        case 1:
                            displayRoomAvailability(standardRooms);
                            System.out.println("     room type: Standard\n" +
                                    "     total rooms:     15\n" +
                                    "     available rooms: " + countAvailable(standardRooms) + "\n" +
                                    "     price per night: ₱2,500/night");
                            daysBooked = choices("     Input number of days to be booked: ",1, 10,"      Invalid! Please input number of days to be booked: ");
                            indexAvailable = newReservation(daysBooked, 1);
                            System.out.println(indexAvailable==-1 ? "     No Available Rooms" : "     Available Room at "+standardRooms[indexAvailable][0]);
                            System.out.print(indexAvailable==-1 ? "\n     -----Reservation Summary-----\n     No Available Room\n" : reservationSummary(guestName, 1, daysBooked, indexAvailable));
                            break;
                        case 2:
                            displayRoomAvailability(deluxeRooms);
                            System.out.println("     room type: Deluxe\n" +
                                    "     total rooms:     10\n" +
                                    "     available rooms: " + countAvailable(deluxeRooms) + "\n" +
                                    "     price per night: ₱4,000/night");
                            daysBooked = choices("     Input number of days to be booked: ",1, 10,"      Invalid! Please input number of days to be booked: ");
                            indexAvailable = newReservation(daysBooked, 2);
                            System.out.println(indexAvailable==-1 ? "     No Available Rooms" : "     Available Room at "+deluxeRooms[indexAvailable][0]);
                            System.out.print(indexAvailable==-1 ? "\n     -----Reservation Summary-----\n     No Available Room\n" : reservationSummary(guestName, 2, daysBooked, indexAvailable));
                            break;
                        case 3:
                            displayRoomAvailability(suiteRooms);
                            System.out.println("     room type: Suite\n" +
                                    "     total rooms:     5\n" +
                                    "     available rooms: " + countAvailable(suiteRooms) + "\n" +
                                    "     price per night: ₱8,000/night");
                            daysBooked = choices("     Input number of days to be booked: ",1, 10,"      Invalid! Please input number of days to be booked: ");
                            indexAvailable = newReservation(daysBooked, 3);
                            System.out.println(indexAvailable==-1 ? "     No Available Rooms" : "     Available Room at "+suiteRooms[indexAvailable][0]);
                            System.out.print(indexAvailable==-1 ? "\n     -----Reservation Summary-----\n     No Available Room\n" : reservationSummary(guestName, 3, daysBooked, indexAvailable));
                            break;
                    }
                    System.out.print("     press any key to continue, press '0' to end: ");
                    running = !keyboard.nextLine().equals("0");
                    break;
                case 3:
                    System.out.println();
                    int roomType = choices(
                            "     Select Room Type (1: Standard, 2: Deluxe, 3: Suite): ",
                            1, 3,
                            "     Invalid room type!");
                    String[][] selectedRooms;
                    int roomPrice;

                    switch (roomType) {
                        case 1:
                            selectedRooms = standardRooms;
                            roomPrice = 2500;
                            break;

                        case 2:
                            selectedRooms = deluxeRooms;
                            roomPrice = 4000;
                            break;

                        default:
                            selectedRooms = suiteRooms;
                            roomPrice = 8000;
                            break;
                    }

                    displayRoomAvailability(selectedRooms);

                    System.out.print("     Input Room Number: ");
                    String roomNumber = keyboard.nextLine();

                    boolean found = false;

                    for (int i = 0; i < selectedRooms.length; i++) {
                        if (selectedRooms[i][0].equalsIgnoreCase(roomNumber)) {
                            found = true;
                            if (selectedRooms[i][1].equals("Occupied")) {
                                System.out.println("     Room is already occupied!");
                            } else if (selectedRooms[i][1].equals("Booked")) {
                                System.out.println("     Room Price: ₱" + roomPrice);
                                System.out.print("     Enter Payment: ₱");
                                double payment = Double.parseDouble(keyboard.nextLine());

                                if (payment >= roomPrice) {
                                    selectedRooms[i][1] = "Occupied";
                                    System.out.println("     Payment Successful!");
                                    System.out.println("     Check-In Successful!");
                                    System.out.println("     Room " + roomNumber
                                            + " is now occupied.");
                                    System.out.println("     Change: ₱"
                                            + (payment - roomPrice));
                                } else {
                                    System.out.println("     Payment Failed!");
                                    System.out.println("     Insufficient payment.");
                                }
                            } else {
                                System.out.println("     Room has no reservation!");
                            }
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("     Room number not found!");
                    }
                    break;
                case 4:
                    System.out.println();
                    System.out.print("     Input Room Number: ");
                    String outRoom = keyboard.nextLine().trim();
                    checkOut(outRoom);
                    System.out.print("     press any key to continue, press '0' to end: ");
                    running = !keyboard.nextLine().equals("0");
                    break;
                case 0:
                    running = false;
                    break;
            }
        } while (running);

        System.out.println(
                """
                                   \n\n\n\n
                                   ⠀⠀⠀⠀⠀          ⢀⣤⠤⠤⠤⠤⠤⠤⠤⠤⠤⠤⢤⣤⣀⣀⡀⠀⠀⠀⠀⠀⠀
                                            ⠀⠀⠀⠀⢀⡼⠋⠀⣀⠄⡂⠍⣀⣒⣒⠂⠀⠬⠤⠤⠬⠍⠉⠝⠲⣄⡀⠀⠀
                                            ⠀⠀⠀⢀⡾⠁⠀⠊⢔⠕⠈⣀⣀⡀⠈⠆⠀⠀⠀⡍⠁⠀⠁⢂⠀⠈⣷⠀⠀
                             ⠀               ⠀⣠⣾⠥⠀⠀⣠⢠⣞⣿⣿⣿⣉⠳⣄⠀⠀⣀⣤⣶⣶⣶⡄⠀⠀⣘⢦⡀
                                             ⢀⡞⡍⣠⠞⢋⡛⠶⠤⣤⠴⠚⠀⠈⠙⠁⠀⠀⢹⡏⠁⠀⣀⣠⠤⢤⡕⠱⣷
                                             ⠘⡇⠇⣯⠤⢾⡙⠲⢤⣀⡀⠤⠀⢲⡖⣂⣀⠀⠀⢙⣶⣄⠈⠉⣸⡄⠠⣠⡿
                                             ⠀⠹⣜⡪⠀⠈⢷⣦⣬⣏⠉⠛⠲⣮⣧⣁⣀⣀⠶⠞⢁⣀⣨⢶⢿⣧⠉⡼⠁
                                             ⠀⠀⠈⢷⡀⠀⠀⠳⣌⡟⠻⠷⣶⣧⣀⣀⣹⣉⣉⣿⣉⣉⣇⣼⣾⣿⠀⡇⠀
                             ⠀                 ⠀⠀⠈⢳⡄⠀⠀⠘⠳⣄⡀⡼⠈⠉⠛⡿⠿⠿⡿⠿⣿⢿⣿⣿⡇⠀⡇⠀
                             ⠀⠀⠀⠀                  ⠀⠙⢦⣕⠠⣒⠌⡙⠓⠶⠤⣤⣧⣀⣸⣇⣴⣧⠾⠾⠋⠀⠀⡇⠀
                             ⠀⠀⠀⠀                  ⠀⠀⠀⠈⠙⠶⣭⣒⠩⠖⢠⣤⠄⠀⠀⠀⠀⠀⠠⠔⠁⡰⠀⣧⠀
                             ⠀⠀⠀⠀⠀⠀⠀⠀⠀                  ⠀⠀⠉⠛⠲⢤⣀⣀⠉⠉⠀⠀⠀⠀⠀⠁⠀⣠⠏⠀
                             ⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀                 ⠀⠀⠀⠀⠀⠈⠉⠉⠛⠒⠲⠶⠤⠴⠒⠚⠁
                             
                        
                     ╭━━━━┳╮╱╱╱╱╱╱╱╭╮╱╱╭╮╱╱╭╮╱╱╱╱╱╭━━━╮╱╱╱╱╱╭╮╱╭╮╱╱╱╱╱╱╱╱╱╱╭━━━━┳╮╱╱╱╱╱╱╭━━━╮╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╭╮
                     ┃╭╮╭╮┃┃╱╱╱╱╱╱╱┃┃╱╱┃╰╮╭╯┃╱╱╱╱╱┃╭━━╯╱╱╱╱╱┃┃╱┃┃╱╱╱╱╱╱╱╱╱╱┃╭╮╭╮┃┃╱╱╱╱╱╱┃╭━╮┃╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱┃┃
                     ╰╯┃┃╰┫╰━┳━━┳━╮┃┃╭╮╰╮╰╯╭┻━┳╮╭╮┃╰━━┳━━┳━╮┃┃╱┃┣━━┳┳━╮╭━━╮╰╯┃┃╰┫╰━┳┳━━╮┃╰━╯┣━┳━━┳━━┳━┳━━┳╮╭┫┃
                     ╱╱┃┃╱┃╭╮┃╭╮┃╭╮┫╰╯╯╱╰╮╭┫╭╮┃┃┃┃┃╭━━┫╭╮┃╭╯┃┃╱┃┃━━╋┫╭╮┫╭╮┃╱╱┃┃╱┃╭╮┣┫━━┫┃╭━━┫╭┫╭╮┃╭╮┃╭┫╭╮┃╰╯┣╯
                     ╱╱┃┃╱┃┃┃┃╭╮┃┃┃┃╭╮╮╱╱┃┃┃╰╯┃╰╯┃┃┃╱╱┃╰╯┃┃╱┃╰━╯┣━━┃┃┃┃┃╰╯┃╱╱┃┃╱┃┃┃┃┣━━┃┃┃╱╱┃┃┃╰╯┃╰╯┃┃┃╭╮┃┃┃┣╮
                     ╱╱╰╯╱╰╯╰┻╯╰┻╯╰┻╯╰╯╱╱╰╯╰━━┻━━╯╰╯╱╱╰━━┻╯╱╰━━━┻━━┻┻╯╰┻━╮┃╱╱╰╯╱╰╯╰┻┻━━╯╰╯╱╱╰╯╰━━┻━╮┣╯╰╯╰┻┻┻┻╯
                     ╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╭━╯┃╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╭━╯┃╱╱╱╱╱╱╱╱
                     ╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╰━━╯╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╱╰━━╯╱╱╱╱╱╱╱╱
                """);
        System.exit(0);
    }

    public static void displayMenu() {
        System.out.print(
                """
                             \s
                             Welcome to the Grand Hotel System\s
                             Please Select an Option:\s
                             1. Check Room Availability\s
                             2. Make New Reservation\s
                             3. Check-In Guest (Walk-in)\s
                             4. Check-Out Guest / Generate Bill\s
                             0. Exit\s
                        """
        );
    }

    public static void displayRoomAvailability(String[][] rooms) {
        System.out.println();
        System.out.printf("%-5s%-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s%n", "", "", day.plusDays(1).format(format), day.plusDays(2).format(format), day.plusDays(3).format(format), day.plusDays(4).format(format), day.plusDays(5).format(format), day.plusDays(6).format(format), day.plusDays(7).format(format), day.plusDays(8).format(format), day.plusDays(9).format(format), day.plusDays(10).format(format));
        for (String[] room : rooms) {
            System.out.printf("%-5s%-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s | %-10s%n", "", room[0], room[1], room[2], room[3], room[4], room[5], room[6], room[7], room[8], room[9], room[10]);
        }
    }

    public static int countAvailable(String[][] rooms) {
        int count = 0;
        for (int i = 0; i < rooms.length; i++) {
                if (rooms[i][1] != "Occupied") {
                    count++;
                }
        }
        return count;
    }

    public static Integer choices(String prompt, int minRange, int maxRange, String errorMessage) {
        Integer selectedValue = null;
        do {
            System.out.print(prompt);
            try {
                selectedValue = Integer.parseInt(keyboard.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(errorMessage);
            }
        } while (selectedValue == null || selectedValue < minRange || selectedValue > maxRange);
        return selectedValue;
    }

    public static int newReservation(int days, int choice) {
        int[] finalDates = new int[days];
        for (int i=1; i<=days; i++) {
            System.out.print("     Date " + i + "(Format: MMM dd): ");
            String newDate = keyboard.nextLine();
            for (int j=1; j<=10; j++) {
                int finalJ = j;
                if (newDate.equals(day.plusDays(j).format(format)) && Arrays.stream(finalDates).anyMatch(x -> x == finalJ)) {i--; break;}
                else if (newDate.equalsIgnoreCase(day.plusDays(j).format(format))) {finalDates[i-1] = j; break;}
                else if (j==10 && !newDate.equalsIgnoreCase(day.plusDays(j).format(format))) i--;
            }
        }
        int index = findAvailable(choice, finalDates);
        return index;
    }

    public static int findAvailable(int choice, int[] dateIndexes) {
        boolean available;
        int indexOfAvailable = -1;
        switch (choice) {
            case 1:
                for (int i = standardRooms.length-1; i >= 0; i--) {
                    available = true;
                    for (int dateIndex : dateIndexes) {
                        if ("Booked".equalsIgnoreCase(standardRooms[i][dateIndex])) {available = false; break;}
                        if ("Occupied".equalsIgnoreCase(standardRooms[i][dateIndex])) {available = false; break;}
                    }
                    if (available) indexOfAvailable = i;
                }
                break;
            case 2:
                for (int i = deluxeRooms.length-1; i >= 0; i--) {
                    available = true;
                    for (int dateIndex : dateIndexes) {
                        if ("Booked".equalsIgnoreCase(deluxeRooms[i][dateIndex])) {available = false; break;}
                        if ("Occupied".equalsIgnoreCase(deluxeRooms[i][dateIndex])) {available = false; break;}
                    }
                    if (available) indexOfAvailable = i;
                }
                break;
            case 3:
                for (int i = suiteRooms.length-1; i >= 0; i--) {
                    available = true;
                    for (int dateIndex : dateIndexes) {
                        if ("Booked".equalsIgnoreCase(suiteRooms[i][dateIndex])) {available = false; break;}
                        if ("Occupied".equalsIgnoreCase(suiteRooms[i][dateIndex])) {available = false; break;}
                    }
                    if (available) indexOfAvailable = i;
                }
                break;
        }
        if (indexOfAvailable!=-1) changeArray(choice, indexOfAvailable, dateIndexes, "Booked");
        return indexOfAvailable;
    }

    public static String reservationSummary(String name, int choice, int daysBooked, int roomReserved) {
        return (
                "\n" +
                        "     -----Reservation Summary-----\n" +
                        "     Guest Name: " + name + "\n" +
                        "     Room Type: " + (choice==1 ? "Standard" : (choice==2 ? "Deluxe" : "Suite")) + "\n" +
                        "     Room Number Assigned: " + (choice==1 ? standardRooms[roomReserved][0] : (choice==2 ? deluxeRooms[roomReserved][0] : suiteRooms[roomReserved][0])) + "\n" +
                        "     Days Booked: " + daysBooked + "\n" +
                        "     Total Reservation Fee Due Now: P" + ((choice==1 ? 2500 : (choice==2 ? 4000 : 8000))*daysBooked) + ".00\n" +
                        "     Update Status: Room " + (choice==1 ? standardRooms[roomReserved][0] : (choice==2 ? deluxeRooms[roomReserved][0] : suiteRooms[roomReserved][0])) + " is now set to 'Booked' by " + name + "\n"
        );
    }

    public static void changeArray(int choice, int indexX, int[] indexY, String changes) {
        for (int i=0; i<indexY.length; i++)
        switch (choice) {
            case 1:
                standardRooms[indexX][indexY[i]] = changes;
                break;
            case 2:
                deluxeRooms[indexX][indexY[i]] = changes;
                break;
            case 3:
                suiteRooms[indexX][indexY[i]] = changes;
                break;
        }
    }
    public static void checkOut(String roomNumber) {
        String[][] rooms;
        int rate;
        char type = roomNumber.isEmpty() ? ' ' : Character.toUpperCase(roomNumber.charAt(0));

        switch (type) {
            case 'S': rooms = standardRooms; rate = 2500; break;
            case 'D': rooms = deluxeRooms;   rate = 4000; break;
            case 'T': rooms = suiteRooms;    rate = 8000; break;
            default:
                System.out.println("     Room number not found!");
                return;
        }

        // find the room row
        int row = -1;
        for (int i = 0; i < rooms.length; i++) {
            if (rooms[i][0].equalsIgnoreCase(roomNumber)) { row = i; break; }
        }
        if (row == -1) {
            System.out.println("     Room number not found!");
            return;
        }

        // must be checked in
        if (!"Occupied".equalsIgnoreCase(rooms[row][1])) {
            System.out.println("     Room " + rooms[row][0] + " is not occupied. Cannot check out.");
            return;
        }

        // count nights
        int nights = 0;
        for (int c = 1; c <= 10; c++) {
            if ("Booked".equalsIgnoreCase(rooms[row][c]) || "Occupied".equalsIgnoreCase(rooms[row][c])) {
                nights++;
            }
        }

        double subtotal   = rate * nights;
        double serviceFee = 250;
        double tax        = (subtotal + serviceFee) * 0.10;
        double total      = subtotal + serviceFee + tax;

        System.out.println("\n     -----Final Bill-----");
        System.out.printf("     Room: %s%n", rooms[row][0]);
        System.out.printf("     Nights: %d%n", nights);
        System.out.printf("     Subtotal:         P%,.2f%n", subtotal);
        System.out.printf("     Service Fee:      P%,.2f%n", serviceFee);
        System.out.printf("     Tax (10%%):        P%,.2f%n", tax);
        System.out.printf("     Total Amount Due: P%,.2f%n", total);

        // payment
        double paid;
        while (true) {
            System.out.print("     Enter Payment: P");
            try {
                paid = Double.parseDouble(keyboard.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("     Invalid amount!");
                continue;
            }
            if (paid >= total) break;
            System.out.println("     Payment Failed! Insufficient amount.");
        }

        System.out.println("     Payment Successful!");
        System.out.printf("     Amount Paid: P%,.2f%n", paid);
        System.out.printf("     Change Due:  P%,.2f%n", paid - total);

        // reset the whole row except the room number
        for (int c = 1; c <= 10; c++) rooms[row][c] = "";

        System.out.println("     Check-Out Complete. Room " + rooms[row][0] + " is now available.");
    }
}
