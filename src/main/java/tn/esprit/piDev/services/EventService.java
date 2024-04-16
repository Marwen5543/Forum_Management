package tn.esprit.piDev.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.piDev.entities.Event;
import tn.esprit.piDev.repositories.EventRepository;
import tn.esprit.piDev.repositories.StandRepository;

import java.util.List;

@Slf4j
@Service
public class EventService implements IEventService {

    @Autowired
    private EventRepository repo;
    @Override
    public List<Event> findAllEvent() {
        return repo.findAll()  ;
    }

    @Override
    public void deleteEvent(Long id) {
        repo.deleteById(id);

    }

    @Override
    public Event UpdateEvent(Event event) {
        repo.save(event);
        return event;
    }

    @Override
    public Event findById(Long id) {
        return repo.findById(id).get();
    }

    @Override
    public Event AddEvent(Event event) {
        repo.save(event);
        return event;
    }
}
