package tn.esprit.piDev.services;

import tn.esprit.piDev.entities.Event;
import tn.esprit.piDev.entities.Stand;

import java.util.List;

public interface IEventService {
    public List<Event> findAllEvent();
    public void deleteEvent(Long id);
    public Event UpdateEvent(Event event);
    public Event findById (Long id);
    public Event AddEvent (Event event);
}
