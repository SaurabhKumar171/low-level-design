package pub_sub_system.services;

import java.util.Optional;
import java.util.UUID;

import pub_sub_system.domain.Subscriber;
import pub_sub_system.domain.Subscription;
import pub_sub_system.domain.Topic;
import pub_sub_system.domain.observer.EmailSubscriber;
import pub_sub_system.domain.observer.RealtimeSubscriber;
import pub_sub_system.repositories.SubscriberRepository;
import pub_sub_system.repositories.SubscriptionRepository;
import pub_sub_system.repositories.TopicRepository;

public class SubscriptionService {
    private SubscriptionRepository subscriptionRepository;
    private SubscriberRepository subscriberRepository;
    private TopicRepository topicRepository;

    public SubscriptionService(SubscriptionRepository subscriptionRepository,
                             SubscriberRepository subscriberRepository,
                             TopicRepository topicRepository) {
        this.subscriptionRepository = subscriptionRepository;
        this.subscriberRepository = subscriberRepository;
        this.topicRepository = topicRepository;
    }

    public Subscription subscribeToTopic(String topicId, String subscriberId) {

        // Find the topic
        Optional<Topic> optionalTopic = topicRepository.findById(topicId);

        if (optionalTopic.isEmpty()) {
            throw new IllegalArgumentException("Topic not found");
        }

        Topic topic = optionalTopic.get();

        // Find the subscriber
        Optional<Subscriber> optionalSubscriber = subscriberRepository.findById(subscriberId);

        if (optionalSubscriber.isEmpty()) {
            throw new IllegalArgumentException("Subscriber not found");
        }

        Subscriber subscriber = optionalSubscriber.get();

        // Create subscription
        Subscription subscription = new Subscription(
                UUID.randomUUID().toString(),
                topicId,
                subscriberId,
                true,
                System.currentTimeMillis()
        );

        subscriptionRepository.save(subscription);

        // Always add subscriber to email list
        EmailSubscriber emailSubscriber = new EmailSubscriber(subscriber.getEmail());

        topic.getMessageSubject().addEmailSubscriber(emailSubscriber);

        // Add to realtime list if subscriber is online
        if (subscriber.isOnline()) {

            RealtimeSubscriber realtimeSubscriber = new RealtimeSubscriber(
                    subscriber.getRealtimeConnectionId(),
                    subscriberId
            );

            topic.getMessageSubject().addRealtimeSubscriber(realtimeSubscriber);
        }

        return subscription;
    }

    public void unsubscribeFromTopic(String topicId, String subscriberId) {
        subscriptionRepository.deactivateSubscription(topicId, subscriberId);
        
        // TODO: Remove from topic subscriber lists
        System.out.println("Unsubscribed " + subscriberId + " from topic " + topicId);
    }
}
