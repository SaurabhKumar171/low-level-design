package pub_sub_system.repositories;

import java.util.List;

import pub_sub_system.domain.Subscription;

public interface SubscriptionRepository {
        Subscription save(Subscription subscription);
        List<Subscription> findByTopic(String topicId);
        List<Subscription> findBySubscriber(String subscriberId);
        void deactivateSubscription(String topicId, String subscriberId);
        void deleteById(String subscriptionId);  
}
