package storage;

import model.FitnessClass;
import model.User;

import java.util.*;

public class DataStore {
    public static final Map<String, User> users = new HashMap<>();
    public static final Map<String, FitnessClass> classes = new HashMap<>();
}