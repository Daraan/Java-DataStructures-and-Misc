package de.unistuttgart.iste.sqa.pse.sheet10.homework.exercise1;

/**
 * This is the implementation of a Location in MenschaergereDichNicht
 *
 * @author Sven Naber
 * @version 1.0
 */
public class Location {
    Zone zone;
    int coordinate;

    /**
     * Class constructor
     *
     * @param zone       the zone (START,FIELD,GOAL) of the piece
     * @param coordinate the coordinate of the piece inside the zone (START 0; GOAL 0-3; FIELD 0-39)
     */
    public Location(Zone zone, int coordinate) {
        this.zone = zone;
        this.coordinate = coordinate;
    }

  
    public Zone getZone() {
        return zone;
    }

   
    
    public void setZone(Zone zone) {
        this.zone = zone;
    }

   
    
    public String toString() {
        return "Zone: " + this.getZone() + ", Coordinate: " + this.getCoordinate();
    }

    
    
    public int getCoordinate() {
        return coordinate;
    }

  
    
    public void setCoordinate(int coordinate) {
        this.coordinate = coordinate;
    }

}
