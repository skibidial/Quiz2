package logic;

import java.util.ArrayList;

public class DataBase {
    private ArrayList<Player> playerList;
    private ArrayList<Region> regionList;

    public DataBase(){
        setPlayerList(new ArrayList<>());
        setRegionList(new ArrayList<>());
    }

    public DataBase(ArrayList<Player> playerList, ArrayList<Region> regionList){
        setPlayerList(playerList);
        setRegionList(regionList);
    }

    public Player addPlayer(String name,Region region) throws Exception{

    }

    public ArrayList<Player> getPlayerList() {
        return playerList;
    }

    public void setPlayerList(ArrayList<Player> playerList) {
        this.playerList = playerList;
    }

    public ArrayList<Region> getRegionList() {
        return regionList;
    }

    public void setRegionList(ArrayList<Region> regionList) {
        this.regionList = regionList;
    }
}
