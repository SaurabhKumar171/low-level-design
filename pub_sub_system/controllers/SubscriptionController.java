package pub_sub_system.controllers;

import pub_sub_system.domain.Subscription;
import pub_sub_system.services.SubscriptionService;

public class SubscriptionController {
    private SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    public Subscription subscribeToTopic(String topicId, String subscriberId) {
        return subscriptionService.subscribeToTopic(topicId, subscriberId);
    }

    public void unsubscribeFromTopic(String topicId, String subscriberId) {
        subscriptionService.unsubscribeFromTopic(topicId, subscriberId);
    }
}

