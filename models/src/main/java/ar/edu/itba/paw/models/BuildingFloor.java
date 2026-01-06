package ar.edu.itba.paw.models;

public class BuildingFloor {
    private final String building;
    private final long floor;

    public BuildingFloor(final String building, final long floor) {
        this.building = building;
        this.floor = floor;
    }
    public String getBuilding() {
        return building;
    }
    public long getFloor() {
        return floor;
    }

}
