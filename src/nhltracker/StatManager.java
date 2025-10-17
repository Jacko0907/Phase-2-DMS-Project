package nhltracker;

import java.util.*;
import java.util.stream.Collectors;

public class StatManager {
    private List<Player> players;
    private FileHandler fileHandler;

    public StatManager(FileHandler fileHandler) {
        this.fileHandler = fileHandler;
        this.players = fileHandler.loadPlayers();
    }

    //Add a player and return success message
    public boolean addPlayer(Player player) {
        boolean exists = players.stream()
                .anyMatch(p -> p.getName().equalsIgnoreCase(player.getName()));

        if (exists) {
            return false;
        }

        players.add(player);
        fileHandler.savePlayers(players);
        return true;
    }


    //List all players in the system
    public List<Player> getAllPlayers() {
        return new ArrayList<>(players);
    }

    //Update a player’s stats by name and return true if successful
    public boolean updatePlayer(String name, Scanner scanner) {
        Optional<Player> playerOpt = players.stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst();

        if (playerOpt.isPresent()) {
            Player p = playerOpt.get();

            System.out.print("Enter new team: ");
            p.setTeam(scanner.nextLine());
            System.out.print("Enter new goals: ");
            p.setGoals(Integer.parseInt(scanner.nextLine()));
            System.out.print("Enter new assists: ");
            p.setAssists(Integer.parseInt(scanner.nextLine()));
            System.out.print("Enter new plus/minus: ");
            p.setPlusMinus(Integer.parseInt(scanner.nextLine()));

            return fileHandler.savePlayers(players);
        }

        return false;
    }

    //Remove player by name and return true if the player was removed
    public boolean removePlayer(String name) {
        boolean removed = players.removeIf(p -> p.getName().equalsIgnoreCase(name));
        return removed && fileHandler.savePlayers(players);
    }

    //Search for a player by name and display only that player
    public Optional<Player> searchByName(String name) {
        return players.stream()
                .filter(p -> p.getName().equalsIgnoreCase(name))
                .findFirst();
    }

    //Filter players by minimum goals
    public List<Player> filterByGoals(int minGoals) {
        return players.stream()
                .filter(p -> p.getGoals() >= minGoals)
                .collect(Collectors.toList());
    }

    //Filter players by minimum assists
    public List<Player> filterByAssists(int minAssists) {
        return players.stream()
                .filter(p -> p.getAssists() >= minAssists)
                .collect(Collectors.toList());
    }

    //Filter players by total points
    public List<Player> filterByPoints(int minPoints) {
        return players.stream()
                .filter(p -> p.getPoints() >= minPoints)
                .collect(Collectors.toList());
    }

    //Filter players by team name
    public List<Player> filterByTeam(String teamName) {
        return players.stream()
                .filter(p -> p.getTeam().equalsIgnoreCase(teamName))
                .collect(Collectors.toList());
    }

    //Return formatted string of players
    public String formatPlayers(List<Player> list) {
        if (list.isEmpty()) {
            return "No players found for your criteria.";
        }
        StringBuilder sb = new StringBuilder();
        for (Player p : list) {
            sb.append(p.toString()).append("\n");
        }
        return sb.toString();
    }
}
