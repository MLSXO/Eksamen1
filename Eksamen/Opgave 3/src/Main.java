import java.util.ArrayList;
import java.util.List;


class Event {
    private String name;
    private String date;
    private double price;
    private int maxCapacity;
    private int bookedTickets;

    public Event(String name, String date, double price, int maxCapacity) {
        this.name = name;
        this.date = date;
        this.price = price;
        this.maxCapacity = maxCapacity;
        this.bookedTickets = 0;
    }

    public boolean isSoldOut() {
        return bookedTickets >= maxCapacity;
    }

    public boolean bookTicket() {
        if (isSoldOut()) {
            return false;
        }
        bookedTickets++;
        return true;
    }

    public int getAvailableSeats() {
        return maxCapacity - bookedTickets;
    }

    public int getBookedTickets() {
        return bookedTickets;
    }

    public String getName() {
        return name;
    }

    public String getEventInfo() {
        return name + " - " + date + " - " + price + " kr - " +
                getAvailableSeats() + "/" + maxCapacity + " ledige pladser";
    }
}


class Concert extends Event {
    private String artist;
    private String genre;

    public Concert(String name, String date, double price, int maxCapacity,
                   String artist, String genre) {
        super(name, date, price, maxCapacity);
        this.artist = artist;
        this.genre = genre;
    }


    public String getEventInfo() {
        return super.getEventInfo() + " - Kunstner: " + artist + " (" + genre + ")";
    }
}


class Workshop extends Event {
    private String instructor;
    private String topic;
    private boolean materialsIncluded;

    public Workshop(String name, String date, double price, int maxCapacity,
                    String instructor, String topic, boolean materialsIncluded) {
        super(name, date, price, maxCapacity);
        this.instructor = instructor;
        this.topic = topic;
        this.materialsIncluded = materialsIncluded;
    }

   
    public String getEventInfo() {
        String materials = materialsIncluded ? "Ja" : "Nej";
        return super.getEventInfo() + " - Instruktør: " + instructor +
                " - Emne: " + topic + " - Materialer inkluderet: " + materials;
    }
}


class EventManager {
    private List<Event> events;

    public EventManager() {
        this.events = new ArrayList<>();
    }

    public void addEvent(Event event) {
        events.add(event);
    }

    public boolean bookTicket(String eventName) {
        for (Event event : events) {
            if (event.getName().equals(eventName)) {
                return event.bookTicket();
            }
        }
        return false;
    }

    public void printAllEvents() {
        System.out.println("Oversigt over alle events ");
        for (Event event : events) {
            System.out.println(event.getEventInfo());
        }
        System.out.println();
    }

    public Event getMostPopularEvent() {
        if (events.isEmpty()) {
            return null;
        }

        Event mostPopular = events.get(0);
        for (Event event : events) {
            if (event.getBookedTickets() > mostPopular.getBookedTickets()) {
                mostPopular = event;
            }
        }
        return mostPopular;
    }
}


public class Main {
    public static void main(String[] args) {
        EventManager manager = new EventManager();


        Concert concert = new Concert("Rockaften", "2025-02-15", 250.0, 100,
                "The Rockers", "Rock");
        Workshop workshop = new Workshop("Java Kursus", "2025-03-01", 500.0, 20,
                "Lars Hansen", "Programmering", true);
        Concert jazzConcert = new Concert("Jazz Night", "2025-02-20", 300.0, 50,
                "Smooth Jazz Band", "Jazz");

        manager.addEvent(concert);
        manager.addEvent(workshop);
        manager.addEvent(jazzConcert);


        manager.bookTicket("Rockaften");
        manager.bookTicket("Rockaften");
        manager.bookTicket("Java Kursus");


        manager.printAllEvents();


        Event popular = manager.getMostPopularEvent();
        System.out.println("Mest populære event: " + popular.getName() +
                " med " + popular.getBookedTickets() + " bookinger");
    }
}