package pub_sub_system.controllers;

import java.util.List;

import pub_sub_system.domain.Topic;
import pub_sub_system.services.TopicService;

public class TopicController {
    private TopicService topicService;

    public TopicController(TopicService topicService) {
        this.topicService = topicService;
    }

    public Topic createTopic(String name) {
        // Validate name
        return topicService.createTopic(name);
    }

    public List<Topic> getAllTopics() {
        return topicService.getAllTopics();
    }

    public void deactivateTopic(String topicId) {
        topicService.deactivateTopic(topicId);
    }
}
