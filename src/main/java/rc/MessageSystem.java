/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package rc;

import java.util.Scanner;

/**
 *
 * @author RC_Student_Lab
 */
public class MessageSystem {

    public static void main(String[] args) {
       
    
        Scanner input = new Scanner(System.in);

        // --- Step 1: Declare and populate arrays ---
        String[] senders = {"Thami", "Mpumi", "Anele", "Lerato", "Monica"};
        String[] recipients = {"0612349765", "0896785325", "0847684589", "0653477938", "06405497751"};
        String[] messages = {
            "Hey Monzo, are you coming to the meeting?",
            "Nzwaki, the report is ready for review.",
            "Helen, please check the new design draft.",
            "Kwanele, let’s schedule a call for tomorrow.",
            "Amanda, remember the team dinner tonight!"
        };
        String[] messageHashes = {"A1", "B2", "C3", "D4", "E5"};
        int[] messageIDs = {101, 102, 103, 104, 105};

        boolean[] deleted = new boolean[messages.length]; // to mark deleted messages

        int choice;

        do {
            System.out.println("\n========= MESSAGE SYSTEM MENU =========");
            System.out.println("1. Display sender and recipient of all sent messages");
            System.out.println("2. Display the longest sent message");
            System.out.println("3. Search message by ID");
            System.out.println("4. Search all messages sent to a particular recipient");
            System.out.println("5. Delete a message using message hash");
            System.out.println("6. Display full report of all sent messages");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();
            input.nextLine(); // clear newline

            switch (choice) {
                case 1:
                    System.out.println("\n--- Senders and Recipients ---");
                    for (int i = 0; i < senders.length; i++) {
                        if (!deleted[i]) {
                            System.out.println("Sender: " + senders[i] + "  ->  Recipient: " + recipients[i]);
                        }
                    }
                    break;

                case 2:
                    System.out.println("\n--- Longest Sent Message ---");
                    int longestIndex = 0;
                    for (int i = 1; i < messages.length; i++) {
                        if (!deleted[i] && messages[i].length() > messages[longestIndex].length()) {
                            longestIndex = i;
                        }
                    }
                    System.out.println("Sender: " + senders[longestIndex]);
                    System.out.println("Recipient: " + recipients[longestIndex]);
                    System.out.println("Message: " + messages[longestIndex]);
                    break;

                case 3:
                    System.out.print("\nEnter message ID to search: ");
                    int idSearch = input.nextInt();
                    boolean found = false;
                    for (int i = 0; i < messageIDs.length; i++) {
                        if (!deleted[i] && messageIDs[i] == idSearch) {
                            System.out.println("Recipient: " + recipients[i]);
                            System.out.println("Message: " + messages[i]);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Message ID not found or deleted.");
                    }
                    break;

                case 4:
                    System.out.print("\nEnter recipient name to search: ");
                    String recSearch = input.nextLine();
                    boolean any = false;
                    System.out.println("\nMessages sent to " + recSearch + ":");
                    for (int i = 0; i < recipients.length; i++) {
                        if (!deleted[i] && recipients[i].equalsIgnoreCase(recSearch)) {
                            System.out.println("- From " + senders[i] + ": " + messages[i]);
                            any = true;
                        }
                    }
                    if (!any) {
                        System.out.println("No messages found for recipient " + recSearch + ".");
                    }
                    break;

                case 5:
                    System.out.print("\nEnter message hash to delete: ");
                    String hash = input.nextLine();
                    boolean deletedMsg = false;
                    for (int i = 0; i < messageHashes.length; i++) {
                        if (messageHashes[i].equalsIgnoreCase(hash)) {
                            deleted[i] = true;
                            deletedMsg = true;
                            System.out.println("Message with hash " + hash + " deleted successfully.");
                            break;
                        }
                    }
                    if (!deletedMsg) {
                        System.out.println("Message hash not found.");
                    }
                    break;

                case 6:
                    System.out.println("\n--- Full Message Report ---");
                    for (int x = 0; x < messages.length; x++) {
                        if (!deleted[x]) {
                            System.out.println("Message ID: " + messageIDs[x]);
                            System.out.println("Hash: " + messageHashes[x]);
                            System.out.println("Sender: " + senders[x]);
                            System.out.println("Recipient: " + recipients[x]);
                            System.out.println("Message: " + messages[x]);
                            System.out.println("------------------------------------");
                        }
                    }
                    break;

                case 0:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 0);

        input.close();
    }
}


