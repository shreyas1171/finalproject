import java.util.ArrayList;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.File;
import java.io.FileNotFoundException;
public class TeamManager {

    private ArrayList<Character> team;

    public void saveTeam(String fileName) {

        try {
            PrintWriter output = new PrintWriter(new FileWriter(fileName));

            for (int i = 0; i < team.size(); i++) {
                output.println(team.get(i).getCharacterClass() + "|" +
                        team.get(i).getName());
            }

            output.close();
            System.out.println("Team saved successfully.");

        } catch (Exception e) {
            System.out.println("Error saving team.");
        }
    }

    public void loadTeam(String fileName) {

        try {
            File file = new File(fileName);
            java.util.Scanner input = new java.util.Scanner(file);

            team.clear();

            while (input.hasNextLine()) {
                String line = input.nextLine();
                String[] parts = line.split("\\|");

                if (parts.length < 2) {
                    continue;
                }
                String type = parts[0];
                String name = parts[1];

                if (type.equalsIgnoreCase("Warrior")) {
                    team.add(new Warrior(name));
                } else if (type.equalsIgnoreCase("Archer")) {
                    team.add(new Archer(name));
                } else if (type.equalsIgnoreCase("Mage")) {
                    team.add(new Mage(name));
                } else if (type.equalsIgnoreCase("Priest")) {
                    team.add(new Priest(name));
                } else if (type.equalsIgnoreCase("Rogue")) {
                    team.add(new Rogue(name));
                }
            }

            input.close();
            System.out.println("Team loaded successfully.");

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");
        }
    }

    public TeamManager() {
        team = new ArrayList<Character>();
    }

    public void addCharacter(Character character) {
        team.add(character);
    }

    public void displayTeam() {

        if (team.size() == 0) {
            System.out.println("Your team is empty.");
        } else {
            for (int i = 0; i < team.size(); i++) {
                System.out.println(team.get(i));
            }
        }
    }

    public ArrayList<Character> getTeam() {
        return team;
    }
}
