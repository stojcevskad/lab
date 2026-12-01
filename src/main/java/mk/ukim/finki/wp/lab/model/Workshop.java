package mk.ukim.finki.wp.lab.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
public class Workshop {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Instructor instructor;

    private String title;
    private String category;
    private double price;
    private int capacity;

    public Workshop(Instructor instructor, String title, String category, double price, int capacity) {
        this.instructor = instructor;
        this.title = title;
        this.category = category;
        this.price = price;
        this.capacity = capacity;
    }
}