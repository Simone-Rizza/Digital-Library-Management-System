package com.biblioteca.collections;

import com.biblioteca.models.Media;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Library implements LibraryComponent {
    private String name;
    private List<LibraryComponent> categories;

    public Library(String name) {
        this.name = name;
        this.categories = new ArrayList<>();
    }

    @Override
    public void add(LibraryComponent component) {
        categories.add(component);
    }

    @Override
    public void remove(LibraryComponent component) {
        categories.remove(component);
    }

    @Override
    public List<Media> getMedia() {
        return categories.stream()
                .flatMap(category -> category.getMedia().stream())
                .toList();
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getSize() {
        return categories.stream()
                .mapToInt(LibraryComponent::getSize)
                .sum();
    }

    @Override
    public void display(int depth) {
        System.out.println("=== " + name + " (" + getSize() + " total items) ===");
        for (LibraryComponent category : categories) {
            category.display(depth);
        }
    }

    public Category findCategory(String categoryName) {
        return categories.stream()
                .filter(c -> c instanceof Category)
                .map(c -> (Category) c)
                .filter(cat -> cat.getName().equals(categoryName))
                .findFirst()
                .orElse(null);
    }

    public List<Media> searchByTitle(String title) {
        return getMedia().stream()
                .filter(media -> media.getTitle().toLowerCase().contains(title.toLowerCase()))
                .toList();
    }

    public List<Media> filterByGenre(String genre) {
        return getMedia().stream()
                .filter(media -> media.getGenre().equalsIgnoreCase(genre))
                .toList();
    }

    public List<Media> getAvailableMedia() {
        return getMedia().stream()
                .filter(Media::isAvailable)
                .toList();
    }

    public List<Media> findMediaByType(String type) {
        return getMedia().stream()
                .filter(media -> media.getMediaType().equalsIgnoreCase(type))
                .toList();
    }

    public Map<String, Long> getMediaCountByType() {
        return getMedia().stream()
                .collect(Collectors.groupingBy(Media::getMediaType, Collectors.counting()));
    }

    public Map<String, Long> getMediaCountByGenre() {
        return getMedia().stream()
                .collect(Collectors.groupingBy(Media::getGenre, Collectors.counting()));
    }

    public List<Media> getTopMediaByDuration(int limit) {
        return getMedia().stream()
                .sorted((m1, m2) -> Double.compare(m2.getDuration(), m1.getDuration()))
                .limit(limit)
                .toList();
    }

    public OptionalDouble getAverageDuration() {
        return getMedia().stream()
                .mapToDouble(Media::getDuration)
                .average();
    }

    public List<Media> findMediaWithComplexCriteria(Predicate<Media> criteria) {
        return getMedia().stream()
                .filter(criteria)
                .toList();
    }

    public boolean hasMediaWithTitle(String title) {
        return getMedia().stream()
                .anyMatch(media -> media.getTitle().equalsIgnoreCase(title));
    }
}