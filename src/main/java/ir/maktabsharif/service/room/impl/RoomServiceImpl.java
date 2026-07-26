package ir.maktabsharif.service.room.impl;

import ir.maktabsharif.exception.RoomNotFoundException;
import ir.maktabsharif.model.Room;
import ir.maktabsharif.repository.room.RoomRepository;
import ir.maktabsharif.repository.room.impl.RoomRepositoryImpl;
import ir.maktabsharif.service.room.RoomService;

public class RoomServiceImpl implements RoomService {
    RoomRepository roomRepository = new RoomRepositoryImpl();

    @Override
    public Long save(Room room) {
        if (room.getRoomNumber().isBlank() || room.getRoomNumber()==null) throw new IllegalArgumentException("Room Number Cannot be Null or Empty!");
        return roomRepository.insert(room);
    }

    @Override
    public Room change(Room room) throws RoomNotFoundException {
        roomRepository.update(room);

        return room;
    }

    @Override
    public Room getById(Long id) throws RoomNotFoundException {
        return roomRepository.findById(id);
    }
}
