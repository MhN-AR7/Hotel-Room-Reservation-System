package ir.maktabsharif;

import ir.maktabsharif.exception.RoomNotFoundException;
import ir.maktabsharif.model.Room;
import ir.maktabsharif.service.room.RoomService;
import ir.maktabsharif.service.room.impl.RoomServiceImpl;

public class MainApp {
    static void main() throws RoomNotFoundException {
        RoomService roomService = new RoomServiceImpl();

//        roomService.save(
//                new Room("1A", true)
//        );
//
//        roomService.save(
//                new Room("1B", false)
//        );
//
//        roomService.save(
//                new Room("2A", false)
//        );
//
//        roomService.save(
//                new Room("2B", true)
//        );

        roomService.change(
                new Room(2L, "1B", true)
        );
    }
}
