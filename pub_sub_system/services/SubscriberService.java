package pub_sub_system.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import pub_sub_system.domain.Subscriber;
import pub_sub_system.domain.Subscription;
import pub_sub_system.domain.Topic;
import pub_sub_system.domain.observer.RealtimeSubscriber;
import pub_sub_system.repositories.MessageDeliveryRepository;
import pub_sub_system.repositories.SubscriberRepository;
import pub_sub_system.repositories.SubscriptionRepository;
import pub_sub_system.repositories.TopicRepository;

public class SubscriberService {
    private SubscriberRepository subscriberRepository;
    private SubscriptionRepository subscriptionRepository;
    private MessageDeliveryRepository messageDeliveryRepository;
    private TopicRepository topicRepository;

    public SubscriberService(SubscriberRepository subscriberRepository, SubscriptionRepository subscriptionRepository, MessageDeliveryRepository messageDeliveryRepository, TopicRepository topicRepository){
        this.subscriberRepository = subscriberRepository;
        this.subscriptionRepository = subscriptionRepository;
        this.messageDeliveryRepository = messageDeliveryRepository;
        this.topicRepository = topicRepository;
    }

    public Subscriber registerSubscriber(String email){
        // validate email

        Subscriber subscriber = new Subscriber(UUID.randomUUID().toString(), email, null, true, System.currentTimeMillis(), System.currentTimeMillis());

        return subscriberRepository.save(subscriber);
    }

    public void goOnline(String subscriberId, String connectionId){
        // TODO : add socket connection as well

        subscriberRepository.updateOnlineStatus(subscriberId, true, connectionId);


        // Add to realtime lists for all active subscriptions

        List<Subscription> subscriptions = subscriptionRepository.findBySubscriber(subscriberId);      // Get all active subscriptions of this subscriber


        // Register subscriber for real-time messages on each topic
        for(Subscription subscription: subscriptions){

            // Find the topic
            Optional<Topic> optionalTopic = topicRepository.findById(subscription.getTopicId());

            if (optionalTopic.isEmpty()) {
                continue;
            }

            Topic topic = optionalTopic.get();

            // Create a real-time subscriber
            RealtimeSubscriber realtimeSubscriber =
                    new RealtimeSubscriber(connectionId, subscriberId);

            // Register subscriber with the topic
            topic.getMessageSubject().addRealtimeSubscriber(realtimeSubscriber);
        }

        // TODO: Push pending deliveries
        pushPendingDeliveries(subscriberId);
    }

    public void goOffline(String subscriberId) {

        // Mark subscriber as offline
        subscriberRepository.updateOnlineStatus(subscriberId, false, null);

        // Get all active subscriptions of this subscriber
        List<Subscription> subscriptions =
                subscriptionRepository.findBySubscriber(subscriberId);

        // Remove subscriber from every subscribed topic
        for (Subscription subscription : subscriptions) {

            Optional<Topic> optionalTopic =
                    topicRepository.findById(subscription.getTopicId());

            if (optionalTopic.isEmpty()) {
                continue;
            }

            Topic topic = optionalTopic.get();

            // Remove this subscriber's realtime connection
            topic.getMessageSubject()
                    .removeRealtimeSubscriber(null);
        }
    }


    private void pushPendingDeliveries(String subscriberId) {
        // TODO: Implement pending delivery logic
        // Step-1 find all the topics he is subscribed to
        // Step-2: for all these topics, find all the messages that are PENDING 
        // STEP-3: Sending out the messages... 
        System.out.println("Pushing pending deliveries for subscriber: " + subscriberId);
    }
}
