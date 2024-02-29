package tn.esprit.piDev.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.piDev.entities.ChatMessage;
import tn.esprit.piDev.entities.Message;

import java.util.ArrayList;
import java.util.List;

public interface ChatMessageRepository extends JpaRepository<ChatMessage,String> {

    List<ChatMessage> findByChatId(String chatId);
}
