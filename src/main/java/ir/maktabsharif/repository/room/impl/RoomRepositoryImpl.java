package ir.maktabsharif.repository.room.impl;

import ir.maktabsharif.exception.DatabaseRepositoryException;
import ir.maktabsharif.exception.RoomNotFoundException;
import ir.maktabsharif.model.Room;
import ir.maktabsharif.repository.room.RoomRepository;
import ir.maktabsharif.util.DatabaseConfig;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

public class RoomRepositoryImpl implements RoomRepository {
    private final EntityManagerFactory emf;

    public RoomRepositoryImpl() {
        this.emf = DatabaseConfig.getEMF();
    }

    @Override
    public Long insert(Room room) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try (em) {
            tx.begin();
            em.persist(room);
            tx.commit();

            return room.getId();
        }
        catch (Exception e) {
            tx.rollback();
            throw new DatabaseRepositoryException("Insertion to Database Failed: " + e.getMessage());
        }
    }

    @Override
    public void update(Room room) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try (em) {
            tx.begin();
            Room oldRoom = em.find(Room.class, room.getId());
            oldRoom.setRoomNumber(room.getRoomNumber());
            oldRoom.setAvailable(room.isAvailable());
            tx.commit();
        }
        catch (Exception e) {
            tx.rollback();
            throw new DatabaseRepositoryException("Update Database Failed: " + e.getMessage());
        }
    }

    @Override
    public Room findById(Long id) throws RoomNotFoundException {
        EntityManager em = emf.createEntityManager();
        try (em) {
            Room room = em.find(Room.class, id);
            if (room == null) throw new RoomNotFoundException("Room Not Found!");

            return room;
        }
    }

//    @Override
//    public boolean existByRoomNum(String roomNumber) {
//        EntityManager em = emf.createEntityManager();
//        try (em) {
//            Room room = em.find(Room.class, roomNumber);
//            return !(room == null);
//        }
//        catch (Exception e) {
//            throw new DatabaseRepositoryException("Exist By Room Number Failed: " + e.getMessage());
//        }
//    }
}
