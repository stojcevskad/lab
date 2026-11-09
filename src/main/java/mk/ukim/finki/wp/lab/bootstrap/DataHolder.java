package mk.ukim.finki.wp.lab.bootstrap;
import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Registration;
import mk.ukim.finki.wp.lab.model.Workshop;
import org.springframework.stereotype.Component;
import mk.ukim.finki.wp.lab.model.Instructor;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataHolder {
    public static List<Workshop> workshops = null;
    public static List<Registration> registrations = null;
    public static List<Instructor> instructors = null;  
    @PostConstruct
    public void init() {
        workshops = new ArrayList<>();
        instructors = new ArrayList<>();
        Instructor i1 = new Instructor(1L, "Ana", "Petrova", "ana@gmail.com", "Java");
        Instructor i2 = new Instructor(2L, "Petar","Doncev", "petardoncev@gmail.com", "DevOps");  
        Instructor i3 = new Instructor(3L, "Jovan","Kocev", "jovankocev@gmail.com", "Web");  
        instructors.add(i1);
        instructors.add(i2);
        instructors.add(i3);
        workshops.add(new Workshop(1L, i1, "Java Basics", "Programming", 1500, 20));
        workshops.add(new Workshop(2L, i1, "Spring Boot", "Programming", 2500, 15));
        workshops.add(new Workshop(3L, i3, "Thymeleaf", "Web", 1200, 10));
        workshops.add(new Workshop(4L, i2, "Docker", "DevOps", 2000, 12));
        workshops.add(new Workshop(5L, i2, "Git", "Tools", 800, 30));
        workshops.add(new Workshop(6L, i3, "SQL", "Databases", 1800, 25));
        workshops.add(new Workshop(7L, i3, "React", "Web", 2200, 18));
        workshops.add(new Workshop(8L, i1, "Python", "Programming", 1400, 22));
        workshops.add(new Workshop(9L, i2, "UX Design", "Design", 1600, 8));
        workshops.add(new Workshop(10L, i2, "Kubernetes", "DevOps", 3000, 0));

        registrations = new ArrayList<>();
    }
}
