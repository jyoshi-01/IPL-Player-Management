package view;

import model.Player;
import java.util.List;

public class PlayerView {
    public void displayPlayer(Player player) {
        System.out.println("=== Player Details ===");
        System.out.println("ID: " + player.getId());
        System.out.println("Name: " + player.getName());
        System.out.println("Team: " + player.getTeam());
        System.out.println("Runs: " + player.getRuns());
        System.out.println("======================");
    }

    public void displayAllPlayers(List<Player> players) {
        System.out.println("=== All Players ===");
        for (Player player : players) {
            System.out.println(player);
        }
        System.out.println("===================");
    }

    public void showMessage(String message) {
        System.out.println(message);
    }
}
