package main;

import controller.PlayerController;
import view.PlayerView;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        PlayerView view = new PlayerView();
        PlayerController controller = new PlayerController(view);

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== IPL Player Management ===");
            System.out.println("1. Add Player");
            System.out.println("2. View All Players");
            System.out.println("3. View Player By ID");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine(); // consume newline
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Team: ");
                    String team = sc.nextLine();
                    System.out.print("Enter Runs: ");
                    int runs = sc.nextInt();
                    controller.addPlayer(id, name, team, runs);
                    break;
                case 2:
                    controller.displayAllPlayers();
                    break;
                case 3:
                    System.out.print("Enter Player ID: ");
                    int searchId = sc.nextInt();
                    controller.displayPlayerById(searchId);
                    break;
                case 4:
                    System.out.println("Exiting... Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
