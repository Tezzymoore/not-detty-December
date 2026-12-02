
import java.util.Scanner;

public class Nokia5510 {

public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    System.out.println("========= NOKIA 5510 ==========");
    System.out.println("1. PHONE BOOK");
    System.out.println("2. MESSAGES");
    System.out.println("3. CHAT");
    System.out.println("4. CALL REGISTER");
    System.out.println("5. TONES");
    System.out.println("6. SETTINGS");
    System.out.println("7. CALL DIVERT");
    System.out.println("8. MUSIC");
    System.out.println("9. GAMES");
    System.out.println("10. CALCULATOR");
    System.out.println("11. REMINDERS");
    System.out.println("12. CLOCK");
    System.out.println("13. PROFILES");
    System.out.println("14. SERVICES");
    System.out.println("15. SIM SERVICES");

    System.out.print("Choose an option: ");
    int option = input.nextInt();

    if (option == 1) {

        System.out.println("PHONE BOOK");
        System.out.println("1. Search");
        System.out.println("2. Service Nos.");
        System.out.println("3. Add name");
        System.out.println("4. Erase");
        System.out.println("5. Edit");
        System.out.println("6. Copy");
        System.out.println("7. Assign tone");
        System.out.println("8. Edit B'card");
        System.out.println("9. Options");
        System.out.println("10. Speed dials");
        System.out.println("11. Voice tags");

        System.out.print("Choose an option: ");
        int phoneChoice = input.nextInt();

        if (phoneChoice == 9) {

            System.out.println("OPTIONS MENU");
            System.out.println("1. Memory in use");
            System.out.println("2. Type of view");
            System.out.println("3. Memory status");

        } else if (phoneChoice == 1) {
            System.out.println("SEARCH");
        } else if (phoneChoice == 2) {
            System.out.println("SERVICE NUMBERS");
        } else if (phoneChoice == 3) {
            System.out.println("ADD NAME");
        } else if (phoneChoice == 4) {
            System.out.println("ERASE");
        } else if (phoneChoice == 5) {
            System.out.println("EDIT");
        } else if (phoneChoice == 6) {
            System.out.println("COPY");
        } else if (phoneChoice == 7) {
            System.out.println("ASSIGN TONE");
        } else if (phoneChoice == 8) {
            System.out.println("EDIT B'CARD");
        } else if (phoneChoice == 10) {
            System.out.println("SPEED DIALS");
        } else if (phoneChoice == 11) {
            System.out.println("VOICE TAGS");
        } else {
            System.out.println("Invalid phone book option.");
        }

    } else if (option == 2) {

        System.out.println("MESSAGES MENU");
        System.out.println("1. Write messages");
        System.out.println("2. Inbox");
        System.out.println("3. Outbox");
        System.out.println("4. Picture messages");
        System.out.println("5. Templates");
        System.out.println("6. Smileys");
        System.out.println("7. Message settings");
        System.out.println("8. Info service");
        System.out.println("9. Voice mailbox number");
        System.out.println("10. Service command editor");

        System.out.print("Choose an option: ");
        int messageChoice = input.nextInt();

        if (messageChoice == 1) {
            System.out.println("WRITE MESSAGE");
        } else if (messageChoice == 2) {
            System.out.println("INBOX");
        } else if (messageChoice == 3) {
            System.out.println("OUTBOX");
        } else if (messageChoice == 4) {
            System.out.println("PICTURE MESSAGES");
        } else if (messageChoice == 5) {
            System.out.println("TEMPLATES");
        } else if (messageChoice == 6) {
            System.out.println("SMILEYS");
        } else if (messageChoice == 7) {
            System.out.println("MESSAGE SETTINGS");
        } else if (messageChoice == 8) {
            System.out.println("INFO SERVICE");
        } else if (messageChoice == 9) {
            System.out.println("VOICE MAILBOX NUMBER");
        } else if (messageChoice == 10) {
            System.out.println("SERVICE COMMAND EDITOR");
        } else {
            System.out.println("Invalid message option.");
        }

    } else if (option == 3) {

        System.out.println("CHAT MENU");

    } else if (option == 4) {

        System.out.println("CALL REGISTER MENU");
        System.out.println("1. Missed calls");
        System.out.println("2. Received calls");
        System.out.println("3. Dialled numbers");
        System.out.println("4. Erase recent call list");
        System.out.println("5. Show call duration");
        System.out.println("6. Show call costs");
        System.out.println("7. Call cost settings");
        System.out.println("8. Prepaid credit");

        System.out.print("Choose an option: ");
        int callChoice = input.nextInt();

        if (callChoice == 5) {

            System.out.println("CALL DURATION OPTIONS");
            System.out.println("1. Last call duration");
            System.out.println("2. All calls duration");
            System.out.println("3. Received calls duration");
            System.out.println("4. Dialled calls duration");
            System.out.println("5. Clear timers");

        } else if (callChoice == 6) {

            System.out.println("CALL COST OPTIONS");
            System.out.println("1. Last call cost");
            System.out.println("2. All calls cost");
            System.out.println("3. Clear counters");

        } else if (callChoice == 7) {

            System.out.println("CALL COST SETTINGS");
            System.out.println("1. Call cost limit");
            System.out.println("2. Show costs in");

        } else if (callChoice == 1) {
            System.out.println("MISSED CALLS");
        } else if (callChoice == 2) {
            System.out.println("RECEIVED CALLS");
        } else if (callChoice == 3) {
            System.out.println("DIALLed NUMBERS");
        } else if (callChoice == 4) {
            System.out.println("ERASE RECENT CALL LIST");
        } else if (callChoice == 8) {
            System.out.println("PREPAID CREDIT");
        } else {
            System.out.println("Invalid call register option.");
        }

    } else if (option == 5) {

        System.out.println("TONES MENU");
        System.out.println("1. Ringing tone");
        System.out.println("2. Ringing volume");
        System.out.println("3. Incoming call alert");
        System.out.println("4. Message alert tone");
        System.out.println("5. Keypad tones");
        System.out.println("6. Warning tones");
        System.out.println("7. Vibrating alert");
        System.out.println("8. Screen saver");

    } else if (option == 6) {

        System.out.println("SETTINGS MENU");
        System.out.println("1. Call settings");
        System.out.println("2. Phone settings");
        System.out.println("3. Security settings");
        System.out.println("4. Restore factory settings");

        System.out.print("Choose an option: ");
        int settingsChoice = input.nextInt();

        if (settingsChoice == 1) {

            System.out.println("CALL SETTINGS");
            System.out.println("1. Automatic redial");
            System.out.println("2. Speed dialling");
            System.out.println("3. Call waiting options");
            System.out.println("4. Own number sending");
            System.out.println("5. Phone line in use");
            System.out.println("6. Automatic answer");

        } else if (settingsChoice == 2) {

            System.out.println("PHONE SETTINGS");
            System.out.println("1. Language");
            System.out.println("2. Cell info display");
            System.out.println("3. Welcome note");
            System.out.println("4. Network selection");
            System.out.println("5. Confirm SIM service actions");

        } else if (settingsChoice == 3) {

            System.out.println("SECURITY SETTINGS");
            System.out.println("1. PIN code request");
            System.out.println("2. Call barring service");
            System.out.println("3. Fixed dialling");
            System.out.println("4. Closed user group");
            System.out.println("5. Security level");
            System.out.println("6. Change access codes");

        } else if (settingsChoice == 4) {

            System.out.println("Factory settings restored");

        } else {

            System.out.println("Invalid settings option.");
        }

    } else if (option == 7) {

        System.out.println("CALL DIVERT MENU");

    } else if (option == 8) {

        System.out.println("MUSIC MENU");
        System.out.println("1. Music player");
        System.out.println("2. Radio");
        System.out.println("3. Recorder");
        System.out.println("4. Track list");

    } else if (option == 9) {

        System.out.println("GAMES MENU");

    } else if (option == 10) {

        System.out.println("CALCULATOR MENU");

    } else if (option == 11) {

        System.out.println("REMINDERS MENU");

    } else if (option == 12) {

        System.out.println("CLOCK MENU");
        System.out.println("1. Alarm clock");
        System.out.println("2. Clock settings");
        System.out.println("3. Date setting");
        System.out.println("4. Stopwatch");
        System.out.println("5. Countdown timer");
        System.out.println("6. Auto update of date and time");

    } else if (option == 13) {

        System.out.println("PROFILES MENU");

    } else if (option == 14) {

        System.out.println("SERVICES MENU");

    } else if (option == 15) {

        System.out.println("SIM SERVICES MENU");

    } else {

        System.out.println("Invalid choice.");
    }

    input.close();
}


}

