package ar.edu.itba.paw.webapp.form;

import ar.edu.itba.paw.webapp.form.validation.UniqueRoom;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
@UniqueRoom
public class RoomForm {
    @NotNull
    private  long enterpriseId;

    @NotEmpty(message = "{room.error.building.notnull}")
    @Size(min = 1, max = 100, message = "{room.error.building.size}")
    private  String building;
    @NotEmpty(message = "{room.error.name.notnull}")
    @Size(min = 1, max = 100, message = "{room.error.name.size}")
    private  String name;

    @NotNull(message = "{room.error.floor.notnull}")

    @Min(value = 0, message = "{room.error.floor.min}")
    private  int floor;
    @NotNull(message = "{room.error.capacity.notnull}")
    @Min(value = 1, message = "{room.error.capacity.min}")
    private  long capacity;

    public String getBuilding() {return building;}

    public String getName() {return name;}

    public int getFloor() {return floor;}
    public long getCapacity() {return capacity;}
    public long getEnterprise() {return enterpriseId;}

    public void setCapacity(long capacity) {this.capacity=capacity;}
    public void setBuilding(String building) {this.building=building;}

    public void setName(String name) {this.name=name;}

    public void setFloor(int floor) {this.floor=floor;}
    public void setEnterprise(long enterpriseId) {this.enterpriseId =enterpriseId;}


}
