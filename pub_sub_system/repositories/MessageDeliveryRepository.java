package pub_sub_system.repositories;

import java.util.List;

import pub_sub_system.domain.MessageDelivery;
import pub_sub_system.domain.MessageDeliveryStatus;

public interface MessageDeliveryRepository {
    MessageDelivery save(MessageDelivery delivery);
    List<MessageDelivery> findPendingBySubscriber(String subscriberId);
    void updateDeliveryStatus(String deliveryId, MessageDeliveryStatus status);
    void deleteById(String deliveryId);
}
