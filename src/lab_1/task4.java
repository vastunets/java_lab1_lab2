package lab_1;

import java.util.Scanner;

public class task4 {

    public static void main(String[] args) {
        System.out.println("Online Messanger");
        double rate = 9.8;
        var nickname = "username";

        String[] all_chats = {
                "1. mom",
                "2. dad",
                "3. sis",
                "4. alina",
                "5. group_chat",
                "\n0. Сlose",
        };
        int[] unread_messages = {
                0,
                1,
                3,
                5,
                134,
        };
        double[] ratings = {
                5.0,
                5.0,
                4.9,
                4.5,
                5.0,
        };
        boolean[] unread = {
                false,
                true,
                true,
                true,
                true,
        };

        System.out.printf("%s (%.1f)\n", nickname, rate);
        for (int i = 0; i < (all_chats.length - 1); i++) {
            System.out.println(all_chats[i] + " " + "(" + unread_messages[i] + ")");
        };
        System.out.println(all_chats[all_chats.length - 1]);
        System.out.println("\nChoose chat: ");
        Scanner scanned = new Scanner(System.in);
        int chat_num;

        while (true) {
            if (!scanned.hasNextInt()) {
                System.out.println("Enter number form 0 to " + ratings.length);
                scanned.next();
                continue;
            }

            chat_num = scanned.nextInt();

            if (chat_num < 0 || chat_num > all_chats.length) {
                System.out.println("Enter number form 0 to " + ratings.length);
                continue;
            }

            break;
        }

        while (chat_num != 0) {
            System.out.printf("\n%s %.1f (%d): %b\n", all_chats[chat_num - 1], ratings[chat_num - 1], unread_messages[chat_num - 1], unread[chat_num - 1]);
            System.out.println("1. Send message");
            System.out.println("2. Mark as read");
            System.out.println("3. Rate user");
            System.out.println("0. To chats");

            System.out.println("\nChoose command: ");
            int com = scanned.nextInt();
            switch (com) {
                case 1:
                    System.out.println("\nEnter your message: ");
                    String empty = scanned.nextLine();
                    String message = scanned.nextLine();
                    System.out.println("\nYour message sent.");
                    System.out.println(message + "\n");
                    break;
                case 2:
                    unread_messages[chat_num - 1] = 0;
                    unread[chat_num - 1] = false;
                    System.out.println("\nYou read all messages from this user.");
                    break;
                case 3:
                    System.out.println("\nRate this user:");
                    double your_rate = scanned.nextDouble();
                    ratings[chat_num - 1] = (ratings[chat_num - 1] + your_rate) / 2;
                    System.out.printf("User rating: %.1f\n", (ratings[chat_num - 1]));
                    break;
                case 0:
                    break;
            }
            for (int i = 0; i < (all_chats.length - 1); i++) {
                System.out.println(all_chats[i] + " " + "(" + unread_messages[i] + ")");
            };
            System.out.println(all_chats[all_chats.length - 1]);
            System.out.println("\nChoose chat: ");
            while (true) {
                if (!scanned.hasNextInt()) {
                    System.out.println("Enter number form 0 to " + ratings.length);
                    scanned.next();
                    continue;
                }

                chat_num = scanned.nextInt();

                if (chat_num < 0 || chat_num > ratings.length) {
                    System.out.println("Enter number form 0 to " + ratings.length);
                    continue;
                }

                break;
            }
        }
    }
}
