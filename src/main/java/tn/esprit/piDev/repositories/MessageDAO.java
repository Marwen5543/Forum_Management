package tn.esprit.piDev.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.piDev.entities.Message;

import java.util.ArrayList;

public interface MessageDAO extends JpaRepository<Message,Long> {

    @Query("SELECT m FROM Message m WHERE m.chat_id = :id ")
    ArrayList<org.springframework.messaging.Message> findAllByChat(Long id);
}
