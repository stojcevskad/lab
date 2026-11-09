package mk.ukim.finki.wp.lab.repository.impl;

import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Workshop;
import mk.ukim.finki.wp.lab.repository.WorkshopRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class InMemoryWorkshopRepository implements WorkshopRepository {

    @Override
    public List<Workshop> findAll() {
        return DataHolder.workshops;
    }

    @Override
    public Optional<Workshop> findByTitle(String title) {
        return DataHolder.workshops.stream()
                .filter(w -> w.getTitle().equals(title))
                .findFirst();
    }
    @Override
    public Optional<Workshop> findById(Long id) {
        return DataHolder.workshops.stream()
                .filter(w -> w.getId().equals(id))
                .findFirst();
    }
    @Override
    public List<Workshop> search(String text, Double maxPrice) {
        return DataHolder.workshops.stream()
                .filter(w -> text == null || text.isEmpty()
                        || w.getTitle().toLowerCase().contains(text.toLowerCase())
                        || w.getCategory().toLowerCase().contains(text.toLowerCase()))
                .filter(w -> maxPrice == null || w.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }
    @Override
    public Workshop save(Workshop workshop) {
        if (workshop.getId() == null) {
            long nextId = DataHolder.workshops.stream()
                    .mapToLong(Workshop::getId)
                    .max()
                    .orElse(0L) + 1;
            workshop.setId(nextId);
        }
        DataHolder.workshops.removeIf(w -> w.getId().equals(workshop.getId()));
        DataHolder.workshops.add(workshop);
        return workshop;
    }

    @Override
    public void deleteById(Long id) {
        DataHolder.workshops.removeIf(w -> w.getId().equals(id));
    }
}