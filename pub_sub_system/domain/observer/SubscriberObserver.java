package pub_sub_system.domain.observer;

import pub_sub_system.domain.Message;

public interface SubscriberObserver {
    void update(Message message);
}
