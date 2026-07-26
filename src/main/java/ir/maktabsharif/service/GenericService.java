package ir.maktabsharif.service;

import ir.maktabsharif.exception.RoomNotFoundException;

public interface GenericService <T, ID> {
    ID save(T t);
    T change(T t) throws RoomNotFoundException;
    T getById(ID id) throws RoomNotFoundException;
}
