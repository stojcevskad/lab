package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Instructor;
import mk.ukim.finki.wp.lab.model.Venue;
import mk.ukim.finki.wp.lab.model.Workshop;
import mk.ukim.finki.wp.lab.repository.InstructorRepository;
import mk.ukim.finki.wp.lab.repository.VenueRepository;
import mk.ukim.finki.wp.lab.repository.WorkshopRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataHolder {

    private final InstructorRepository instructorRepository;
    private final WorkshopRepository workshopRepository;
    private final VenueRepository venueRepository;

    public DataHolder(InstructorRepository instructorRepository,
                      WorkshopRepository workshopRepository,
                      VenueRepository venueRepository) {
        this.instructorRepository = instructorRepository;
        this.workshopRepository = workshopRepository;
        this.venueRepository = venueRepository;
    }

    @PostConstruct
    public void init() {
        if (venueRepository.count() == 0) {
            venueRepository.save(new Venue("Lab 1", "Computer lab on the first floor"));
            venueRepository.save(new Venue("Lab 2", "Computer lab on the second floor"));
            venueRepository.save(new Venue("Main Hall", "Large hall for bigger groups"));
        }

        if (instructorRepository.count() == 0) {
            instructorRepository.save(new Instructor("Ana", "Petrova", "ana@gmail.com", "Java"));
            instructorRepository.save(new Instructor("Petar", "Doncev", "petardoncev@gmail.com", "DevOps"));
            instructorRepository.save(new Instructor("Jovan", "Kocev", "jovankocev@gmail.com", "Web"));
        }

        List<Instructor> instructors = instructorRepository.findAll();
        List<Venue> venues = venueRepository.findAll();
        if (instructors.size() < 3 || venues.size() < 3) {
            return;
        }
        Instructor i1 = instructors.get(0);
        Instructor i2 = instructors.get(1);
        Instructor i3 = instructors.get(2);
        Venue v1 = venues.get(0);
        Venue v2 = venues.get(1);
        Venue v3 = venues.get(2);

        if (workshopRepository.count() == 0) {
            save(i1, v1, "Java Basics", "Programming", 1500, 20);
            save(i1, v1, "Spring Boot", "Programming", 2500, 15);
            save(i3, v2, "Thymeleaf", "Web", 1200, 10);
            save(i2, v2, "Docker", "DevOps", 2000, 12);
            save(i2, v3, "Git", "Tools", 800, 30);
            save(i3, v2, "SQL", "Databases", 1800, 25);
            save(i3, v1, "React", "Web", 2200, 18);
            save(i1, v3, "Python", "Programming", 1400, 22);
            save(i2, v1, "UX Design", "Design", 1600, 8);
            save(i2, v3, "Kubernetes", "DevOps", 3000, 0);
        }
    }

    private void save(Instructor instructor, Venue venue, String title,
                      String category, double price, int capacity) {
        Workshop workshop = new Workshop(instructor, title, category, price, capacity);
        workshop.setVenue(venue);
        workshopRepository.save(workshop);
    }
}
