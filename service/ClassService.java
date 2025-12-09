package service;

import enums.ClassType;
import model.FitnessClass;
import storage.DataStore;

import java.time.LocalDateTime;

public class ClassService {
    public FitnessClass createClass(String id, ClassType type, LocalDateTime startTime, int capacity) {
        FitnessClass fitnessClass = new FitnessClass(id, type, startTime, capacity);
        DataStore.classes.put(id, fitnessClass);
        return fitnessClass;
    }

    public boolean cancelClass(String id) {
        return DataStore.classes.remove(id) != null;
    }

    public FitnessClass getClassById(String id) {
        return DataStore.classes.get(id);
    }
}