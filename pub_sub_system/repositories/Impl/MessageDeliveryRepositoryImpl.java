package pub_sub_system.repositories.Impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import pub_sub_system.domain.MessageDelivery;
import pub_sub_system.domain.MessageDeliveryStatus;
import pub_sub_system.repositories.MessageDeliveryRepository;

public class MessageDeliveryRepositoryImpl implements MessageDeliveryRepository {
    private Map<String, MessageDelivery> deliveries = new ConcurrentHashMap<>();

    @Override
    public MessageDelivery save(MessageDelivery delivery) {
        deliveries.put(delivery.getId(), delivery);
        return delivery;
    }

    @Override
    public List<MessageDelivery> findPendingBySubscriber(String subscriberId) {

        List<MessageDelivery> result = new ArrayList<>();

        for (MessageDelivery messageDelivery : deliveries.values()) {

            if (messageDelivery.getSubscriberId().equals(subscriberId)
                    && messageDelivery.getStatus() == MessageDeliveryStatus.PENDING) {

                result.add(messageDelivery);
            }
        }

        return result;
    }

    @Override
    public void updateDeliveryStatus(String deliveryId, MessageDeliveryStatus status) {

        if (deliveryId == null || status == null) {
            throw new IllegalArgumentException("Delivery ID and status cannot be null");
        }

        MessageDelivery delivery = deliveries.get(deliveryId);

        if (delivery == null) {
            return;
        }

        delivery.setStatus(status);

        // Record acknowledgement time when subscriber acknowledges the message.
        if (status == MessageDeliveryStatus.ACKNOWLEDGED) {
            delivery.setAcknowledgedAt(System.currentTimeMillis());
        }
    }

    @Override
    public void deleteById(String deliveryId) {
        deliveries.remove(deliveryId);
    }
}
