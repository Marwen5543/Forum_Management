package tn.esprit.piDev.controllers;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.piDev.entities.Event;
import tn.esprit.piDev.entities.Stand;
import tn.esprit.piDev.services.IEventService;
import tn.esprit.piDev.services.IStandService;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@AllArgsConstructor
@RequestMapping("/event")
public class EventRestController {
    @Autowired
    IEventService eventService;

    @GetMapping("/retrieve-all-events")
    public List<Event> getEvents() {
        List<Event> listStands = eventService.findAllEvent();
        return listStands;
    }

    @GetMapping("/retrieve-event/{event-id}")
    public Event retrieveEvents(@PathVariable("stand-id") Long chId) {
        Event event = eventService.findById(chId);
        return event;
    }

    @PostMapping("/add-event")
    public Event addEvent(@RequestBody Event s) {
        Event event = eventService.AddEvent(s);
        return event;
    }

    @DeleteMapping("/remove-event/{event-id}")
    public void removeEvent(@PathVariable("event-id") Long chId) {
        eventService.deleteEvent(chId);
    }

    @PutMapping("/modify-event")
    public Event modifyEvent(@RequestBody Event s) {
        Event event = eventService.UpdateEvent(s);
        return event;
    }

}
