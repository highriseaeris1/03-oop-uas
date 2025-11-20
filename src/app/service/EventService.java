package app.service;

import app.dao.EventDAO;
import app.model.Event;
import java.util.List;

public class EventService {
    private EventDAO eventDAO;

    public EventService() {
        this.eventDAO = new EventDAO();
    }

    public List<Event> getAllEvents() {
        return eventDAO.getAllEvents();
    }

    public boolean createEvent(Event event) {
        if (event.getNama() == null || event.getNama().isEmpty()) return false;
        if (event.getTanggal() == null) return false;
        return eventDAO.insert(event);
    }

    public boolean updateEvent(Event event) {
        return eventDAO.update(event);
    }

    public boolean deleteEvent(int eventId) {
        return eventDAO.delete(eventId);
    }
}