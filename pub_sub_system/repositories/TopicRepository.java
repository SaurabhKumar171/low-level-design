package pub_sub_system.repositories;

import java.util.List;
import java.util.Optional;

import pub_sub_system.domain.Topic;

public interface TopicRepository {
    Topic save(Topic topic);
    List<Topic> findAll();
    Optional<Topic> findById(String topicId);
    void deleteById(String topicId);
}