package ir.maktabsharif.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Room {
    @Id
    @GeneratedValue
    private Long id;
    @Column(name = "room_number", nullable = false, unique = true)
    private String roomNumber;
    private boolean available;

    public Room(Long id, String roomNumber, boolean available) {
        this.id = id;
        this.roomNumber = roomNumber;
        this.available = available;
    }

    public Room(String roomNumber, boolean available) {
        this.roomNumber = roomNumber;
        this.available = available;
    }

    public Room() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    @Override
    public String toString() {
        return "Room{" +
                "id=" + id +
                ", roomNumber='" + roomNumber + '\'' +
                ", available=" + available +
                '}';
    }
}
