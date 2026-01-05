package model;

public class Rider {
    private final String name;
    private final String id;
    private Location currentLocation;

    public Rider(String id, String name){
        this.name = name;
        this.id = id;
    }

    public String getName(){
        return name;
    }
    public String getId(){
        return id;
    }

    public Location getCurrentLocation(){
        return currentLocation;
    }

    public void setCurrentLocation(Location currentLocation){
        this.currentLocation = currentLocation;
    }

}
