package models;

import java.util.List;

public interface Notification {
    void sendNotification(List<User> users);
}
