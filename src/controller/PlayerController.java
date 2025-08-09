package controller;

import model.Player;
import view.PlayerView;
import java.util.ArrayList;
import java.util.List;

public class PlayerController {
    private List<Player> players = new ArrayList<>();
    private PlayerView view;

    public PlayerController(PlayerView view) {
        this.view = view;
    }

    public void addPlayer(int id, String name, String team, int runs) {
        Player player = new Player(id, name, team, runs);
        players.add(player);
        view.showMessage("Player added successfully: " + name);
    }

    public void displayAllPlayers() {
        view.displayAllPlayers(players);
    }

    public void displayPlayerById(int id) {
        for (Player player : players) {
            if (player.getId() == id) {
                view.displayPlayer(player);
                return;
            }
        }
        view.showMessage("Player not found with ID: " + id);
    }
}
