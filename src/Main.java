/*
 * I certify that the Java code I am submitting is all my own work.
 * None of the code is copied from any source or any person.
 * I did not use AI to generate the code for my program.
 * Signed: Shreyas Nagaprasad,Theron Lee,Angel olivares
 * Date: 12/16/2026
 */
/**
 * @author Shreyas Nagaprasad,Theron Lee,Angel olivares
 * Date: 12/16/2026
 * Class: CSS405
 * Assignment: Project - Final
 * File Name: Main.java
 * Description: The Monster Battle Arena is a Java program that allows users to manage a battle
 *  * between different characters. Users can add new Characters, view Teams,
 *  * battle an oponent, and save or load Teams using a text file.
 *
 *
 * References: include links to your references. At a minimum, you should always
 * reference the class textbook and the course notes.
 */

import java.util.Scanner;

public class Main {
    // Create shared objects that can be used by all static methods.
    static Scanner scanner = new Scanner(System.in);
    static TeamManager newManager = new TeamManager();
    static BattleManager newBattleManager = new BattleManager();

    public static void main(String[] args) {
        // Store the user's menu selection.
        int choice;

        // Repeat the menu until the user chooses to quit.
        do {
            displayMenu();
            choice = getMenuChoice(scanner);

            switch (choice) {

                case 1:
                    viewTeam();
                    break;

                case 2:
                    addCharacter();
                    break;

                case 3:
                    battleOpponent();
                    break;

                case 4:
                    saveTeam();
                    break;

                case 5:
                    loadTeam();
                    break;

                case 6:
                    System.out.println("Thank you for playing!");
                    break;
            }

        } while (choice != 6);

        scanner.close();
    }

    /**
     * Method Name: displayMenu
     * Description: Displays the main menu options.
     */
    public static void displayMenu() {

        System.out.println("==========================");
        System.out.println("       BATTLE ARENA");
        System.out.println("==========================");
        System.out.println("1. View Team");
        System.out.println("2. Add Character");
        System.out.println("3. Battle Opponent");
        System.out.println("4. Save Team");
        System.out.println("5. Load Team");
        System.out.println("6. Quit");
    }

    /**
     * Method Name: getMenuChoice
     * Description: Gets and validates the user's menu selection.
     *
     * @param scanner Scanner used to read user input.
     * @return The valid menu selection.
     */
    public static int getMenuChoice(Scanner scanner) {

        int selection;

        System.out.println("Please make a selection from the menu.");

        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a number.");
            scanner.nextLine();
        }

        selection = scanner.nextInt();
        scanner.nextLine();

        while (selection < 1 || selection > 6) {

            System.out.println("Invalid choice.");
            System.out.println("Please make a selection from the menu.");

            while (!scanner.hasNextInt()) {
                System.out.println("Please enter a number.");
                scanner.nextLine();
            }

            selection = scanner.nextInt();
            scanner.nextLine();
        }

        return selection;
    }

    /**
     * Method Name: viewTeam
     * Description: Displays the characters currently in the team.
     */
    public static void viewTeam() {

        newManager.displayTeam();
    }

    /**
     * Method Name: addCharacter
     * Description: Allows the user to create and add a character.
     */
    public static void addCharacter() {

        Character newCharacter;

        String name;
        int type;

        System.out.println("\n====== ADD CHARACTER ======");
        System.out.println("1. Warrior");
        System.out.println("2. Archer");
        System.out.println("3. Mage");
        System.out.println("4. Priest");
        System.out.println("5. Rogue");

        do {

            System.out.print("Choose character type (1-5): ");

            while (!scanner.hasNextInt()) {
                System.out.println("Please enter a number.");
                scanner.nextLine();
                System.out.print("Choose character type (1-5): ");
            }

            type = scanner.nextInt();
            scanner.nextLine();

            if (type < 1 || type > 5) {
                System.out.println("Invalid character type.");
            }

        } while (type < 1 || type > 5);

        System.out.print("Enter character name: ");
        name = scanner.nextLine();

        if (type == 1) {
            newCharacter = new Warrior(name);

        } else if (type == 2) {
            newCharacter = new Archer(name);

        } else if (type == 3) {
            newCharacter = new Mage(name);

        } else if (type == 4) {
            newCharacter = new Priest(name);

        } else {
            newCharacter = new Rogue(name);
        }

        newManager.addCharacter(newCharacter);

    }

    /**
     * Method Name: battleOpponent
     * Description: Starts a battle using the current team.
     */
    public static void battleOpponent() {

        newBattleManager.startBattle(newManager);
    }

    /**
     * Method Name: saveTeam
     * Description: Saves the current team to a file.
     */
    public static void saveTeam() {

        newManager.saveTeam("team.txt");
    }

    /**
     * Method Name: loadTeam
     * Description: Loads a previously saved team from a file.
     */
    public static void loadTeam() {

        newManager.loadTeam("team.txt");
    }
}