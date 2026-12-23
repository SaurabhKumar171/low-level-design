package pub_sub_system.repositories.Impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import pub_sub_system.domain.Subscription;
import pub_sub_system.repositories.SubscriptionRepository;

public class SubscriptionRepositoryImpl  implements SubscriptionRepository {
    private Map<String, Subscription> subscriptions = new ConcurrentHashMap<>();

    @Override
    public Subscription save(Subscription subscription) {
        subscriptions.put(subscription.getId(), subscription);
        return subscription;
    }

    @Override
    public List<Subscription> findByTopic(String topicId) {

        List<Subscription> result = new ArrayList<>();

        for (Subscription subscription : subscriptions.values()) {

            if (subscription.getTopicId().equals(topicId)
                    && subscription.isActive()) {

                result.add(subscription);
            }
        }

        return result;
    }

    @Override
    public List<Subscription> findBySubscriber(String subscriberId) {

        List<Subscription> result = new ArrayList<>();

        for (Subscription subscription : subscriptions.values()) {

            if (subscription.getSubscriberId().equals(subscriberId)
                    && subscription.isActive()) {

                result.add(subscription);
            }
        }

        return result;
    }

    @Override
    public void deactivateSubscription(String topicId, String subscriberId) {

        for (Subscription subscription : subscriptions.values()) {

            if (subscription.getTopicId().equals(topicId)
                    && subscription.getSubscriberId().equals(subscriberId)) {

                subscription.setActive(false);
                return;
            }
        }
    }

    @Override
    public void deleteById(String subscriptionId) {
        subscriptions.remove(subscriptionId);
    }
}
