package pub_sub_system.controllers;

import pub_sub_system.domain.Message;
import pub_sub_system.services.PublisherService;

public class PublisherController {
    private PublisherService publisherService;

    public PublisherController(PublisherService publisherService) {
        this.publisherService = publisherService;
    }

    public Message publishMessage(String topicId, String content) {
        return publisherService.publishMessage(topicId, content);
    }
}
