package logic;

import java.util.ArrayList;

public class Region {
    private String name;
    private ArrayList<Player> playersList;
    private ArrayList<Quest> questsList;
    public Region(String name){
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if(name.isBlank()){
            this.name = "Nowhere";
            return;
        }
        this.name = name;
    }
    public int getPlayerCount()
    {
        return playersList.size();
    }
    public double getRegionRank()
    {

    }
    public ArrayList<Quest>getAvailableQuests(Player viewer)
    {
        return questsList;
    }
    public void addPlayerToRegion(Player p)
    {
        playersList.add(p);
    }
    public void addQuestToRegion(Quest q)
    {
        questsList.add(q);
    }

    public ArrayList<Player> getPlayersList() {
        return playersList;
    }

    public void setPlayersList(ArrayList<Player> playersList) {
        this.playersList = playersList;
    }

    public ArrayList<Quest> getQuestsList() {
        return questsList;
    }

    public void setQuestsList(ArrayList<Quest> questsList) {
        this.questsList = questsList;
    }
}
