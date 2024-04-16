package tn.esprit.piDev.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.piDev.entities.Message;

import java.util.List;

public interface MessageDAO extends JpaRepository<Message,String> {
    @Query("SELECT m FROM Message m WHERE m.chat_id = :id ")
    List<Message> findAllByChat(Long id);
}
