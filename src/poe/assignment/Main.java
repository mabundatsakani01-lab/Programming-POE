package poe.assignment;

import java.util.Scanner;

/**
 * Runs the program: register, login, then QuickChat messaging menu.
 */
public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Validator validator = new Validator();

        // -------- REGISTER LOOP --------
        boolean registered = false;
        while (!registered) {

            System.out.println("\n=== REGISTER ===");
            System.out.print("Username: ");
            String username = input.nextLine();
            System.out.print("Password: ");
            String password = input.nextLine();
            System.out.print("Phone: ");
            String phone = input.nextLine();

            String result = validator.registerUser(username, password, phone);
            System.out.println(result);

            if (result.equals("User registered successfully.")) {
                registered = true;
            } else {
                System.out.println("Fix errors and try again.");
            }
        }

        // -------- LOGIN LOOP --------
        boolean loggedIn = false;
        while (!loggedIn) {

            System.out.println("\n=== LOGIN ===");
            System.out.print("Username: ");
            String username = input.nextLine();
            System.out.print("Password: ");
            String password = input.nextLine();
            System.out.print("Phone: ");
            String phone = input.nextLine();

            if (validator.login(username, password, phone)) {
                System.out.println("Login successful.");
                loggedIn = true;
            } else {
                System.out.println("Login failed. Try again.");
            }
        }

        // -------- WELCOME MESSAGE --------
        System.out.println("\nWelcome to QuickChat.");

        // -------- NUMBER OF MESSAGES --------
        int numMessages = 0;
        while (numMessages <= 0) {
            System.out.print("How many messages would you like to send? ");
            try {
                numMessages = Integer.parseInt(input.nextLine());
                if (numMessages <= 0) {
                    System.out.println("Please enter a number greater than 0.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }

        // -------- MAIN MENU LOOP --------
        boolean running = true;
        int messagesSentSoFar = 0;

        while (running) {

            System.out.println("\n=== QUICKCHAT MENU ===");
            System.out.println("1) Send Messages");
            System.out.println("2) Show Recently Sent Messages");
            System.out.println("3) Quit");
            System.out.print("Select an option: ");

            String menuChoice = input.nextLine();

            switch (menuChoice) {

                // -------- OPTION 1: SEND MESSAGES --------
                case "1":
                    if (messagesSentSoFar >= numMessages) {
                        System.out.println("You have reached your message limit of " + numMessages + ".");
                        break;
                    }

                    // Collect message details
                    System.out.print("Enter recipient cell number: ");
                    String recipient = input.nextLine();

                    System.out.print("Enter your message: ");
                    String messageText = input.nextLine();

                    // Validate message length
                    if (messageText.length() > 250) {
                        int over = messageText.length() - 250;
                        System.out.println("Message exceeds 250 characters by " + over + "; please reduce the size.");
                        break;
                    }

                    // Create message object
                    Message message = new Message(recipient, messageText);

                    // Validate recipient
                    String recipientCheck = message.checkRecipientCell();
                    System.out.println(recipientCheck);

                    if (!recipientCheck.equals("Cell phone number successfully captured.")) {
                        break;
                    }

                    // Send, store or disregard
                    String outcome = message.sentMessage();
                    System.out.println(outcome);

                    // Display full message details if sent
                    if (outcome.equals("Message successfully sent.")) {
                        messagesSentSoFar++;
                        System.out.println("\n--- Message Details ---");
                        System.out.println("Message ID   : " + message.getMessageID());
                        System.out.println("Message Hash : " + message.getMessageHash());
                        System.out.println("Recipient    : " + message.getRecipient());
                        System.out.println("Message      : " + message.getMessageText());
                    }

                    // Display total when limit reached
                    if (messagesSentSoFar == numMessages) {
                        System.out.println("\nAll messages sent!");
                        System.out.println("Total messages sent: " + Message.returnTotalMessages());
                    }
                    break;

                // -------- OPTION 2: SHOW RECENTLY SENT --------
                case "2":
                    System.out.println("Coming Soon.");
                    break;

                // -------- OPTION 3: QUIT --------
                case "3":
                    System.out.println("Total messages sent: " + Message.returnTotalMessages());
                    System.out.println("Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Please select a valid option.");
                    break;
            }
        }
    }
}