package pub_sub_system.repositories;

import java.util.Optional;

import pub_sub_system.domain.Message;

public interface MessageRepository {
    Message save(Message message);
    Optional<Message> findById(String messageId);
    void deleteById(String messageId);        
}
