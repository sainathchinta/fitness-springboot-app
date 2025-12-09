package service;

import enums.Tier;
import model.User;
import storage.DataStore;

public class UserService {
    public User registerUser(String id, String name, Tier tier) {
        User user = new User(id, name, tier);
        DataStore.users.put(id, user);
        return user;
    }

    public User getUser(String id) {
        return DataStore.users.get(id);
    }
}