package bookingSystem;
import java.util.ArrayList;
import java.util.List;

public class Room {

    // the quantity of different rooms
    private int vipRoom;
    private int deluxeRoom;
    private int standardRoom;

    // getter
    public int getVipRoom() {
        return vipRoom;
    }

    public int getDeluxeRoom() {
        return deluxeRoom;
    }

    public int getStandardRoom() {
        return standardRoom;
    }

    // setter
    public void setVipRoom(int vipRoom) {
        this.vipRoom = vipRoom;
    }

    public void setDeluxeRoom(int deluxeRoom) {
        this.deluxeRoom = deluxeRoom;
    }

    public void setStandardRoom(int standardRoom) {
        this.standardRoom = standardRoom;
    }

    // constructor
    public Room(int vipRoom, int deluxeRoom, int standardRoom) {
        setVipRoom(vipRoom);
        setDeluxeRoom(deluxeRoom);
        setStandardRoom(standardRoom);
    }

    public Room(){

    }

    public int checkRoom(String roomType){
    	
    }

}