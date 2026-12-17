package lab_1;

public class task2 {

    public static void main(String[] args) {
        System.out.println("Online Messanger");
        int chats_num = 5;
        double rate = 9.8;
        var nickname = "username";

        String[] all_chats = {
                "mom",
                "dad",
                "sis",
                "alina",
                "group_chat",
        };
        int[] unread_messages = {
                0,
                1,
                3,
                5,
                134,
        };
        boolean[] unread = {
                false,
                true,
                true,
                true,
                true,
        };

        System.out.printf("%s (%.1f)", nickname, rate);
        System.out.printf("\n\n%s (%d): %b\n", all_chats[3], unread_messages[3], unread[3]);
        System.out.println("Send message");
        System.out.println("Mark as read");
        System.out.println("Rate user");
        System.out.println("Delete chat");
    }
}
