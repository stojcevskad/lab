package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Instructor;
import mk.ukim.finki.wp.lab.model.Workshop;
import mk.ukim.finki.wp.lab.repository.InstructorRepository;
import mk.ukim.finki.wp.lab.repository.WorkshopRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataHolder {

    private final InstructorRepository instructorRepository;
    private final WorkshopRepository workshopRepository;

    public DataHolder(InstructorRepository instructorRepository, WorkshopRepository workshopRepository) {
        this.instructorRepository = instructorRepository;
        this.workshopRepository = workshopRepository;
    }

    @PostConstruct
    public void init() {
        if (instructorRepository.count() == 0) {
            instructorRepository.save(new Instructor("Ana", "Petrova", "ana@gmail.com", "Java"));
            instructorRepository.save(new Instructor("Petar", "Doncev", "petardoncev@gmail.com", "DevOps"));
            instructorRepository.save(new Instructor("Jovan", "Kocev", "jovankocev@gmail.com", "Web"));
        }

        List<Instructor> instructors = instructorRepository.findAll();
        if (instructors.size() < 3) {
            return;
        }
        Instructor i1 = instructors.get(0);
        Instructor i2 = instructors.get(1);
        Instructor i3 = instructors.get(2);

        if (workshopRepository.count() == 0) {
            workshopRepository.save(new Workshop(i1, "Java Basics", "Programming", 1500, 20));
            workshopRepository.save(new Workshop(i1, "Spring Boot", "Programming", 2500, 15));
            workshopRepository.save(new Workshop(i3, "Thymeleaf", "Web", 1200, 10));
            workshopRepository.save(new Workshop(i2, "Docker", "DevOps", 2000, 12));
            workshopRepository.save(new Workshop(i2, "Git", "Tools", 800, 30));
            workshopRepository.save(new Workshop(i3, "SQL", "Databases", 1800, 25));
            workshopRepository.save(new Workshop(i3, "React", "Web", 2200, 18));
            workshopRepository.save(new Workshop(i1, "Python", "Programming", 1400, 22));
            workshopRepository.save(new Workshop(i2, "UX Design", "Design", 1600, 8));
            workshopRepository.save(new Workshop(i2, "Kubernetes", "DevOps", 3000, 0));
        }
    }
}