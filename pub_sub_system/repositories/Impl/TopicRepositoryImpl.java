package pub_sub_system.repositories.Impl;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

import pub_sub_system.domain.Topic;
import pub_sub_system.repositories.TopicRepository;

public class TopicRepositoryImpl implements TopicRepository{
    private Map<String, Topic> topics = new ConcurrentHashMap<>();

    @Override
    public Topic save(Topic topic) {
        topics.put(topic.getId(), topic);
        return topic;
    }

    @Override
    public List<Topic> findAll() {
        return new ArrayList<>(topics.values());
    }

    @Override
    public Optional<Topic> findById(String topicId) {
        return Optional.ofNullable(topics.get(topicId));
    }

    @Override
    public void deleteById(String topicId) {
        topics.remove(topicId);
    }
}
