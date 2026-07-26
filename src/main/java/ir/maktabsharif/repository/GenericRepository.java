package ir.maktabsharif.repository;

import ir.maktabsharif.exception.RoomNotFoundException;

public interface GenericRepository <T, ID> {
    ID insert(T t);
    void update(T t);
    T findById(ID id) throws RoomNotFoundException;
}
