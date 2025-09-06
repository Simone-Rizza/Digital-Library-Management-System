package com.biblioteca.collections;

import com.biblioteca.models.Media;
import java.util.*;

public class Category implements LibraryComponent {
    private String name;
    private List<LibraryComponent> components;

    public Category(String name) {
        this.name = name;
        this.components = new ArrayList<>();
    }

    @Override
    public void add(LibraryComponent component) {
        components.add(component);
    }

    @Override
    public void remove(LibraryComponent component) {
        components.remove(component);
    }

    @Override
    public List<Media> getMedia() {
        List<Media> allMedia = new ArrayList<>();
        for (LibraryComponent component : components) {
            allMedia.addAll(component.getMedia());
        }
        return allMedia;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getSize() {
        return components.stream()
                .mapToInt(LibraryComponent::getSize)
                .sum();
    }

    @Override
    public void display(int depth) {
        System.out.println("  ".repeat(depth) + "+ " + name + " (" + getSize() + " items)");
        for (LibraryComponent component : components) {
            component.display(depth + 1);
        }
    }

    public List<LibraryComponent> getComponents() {
        return new ArrayList<>(components);
    }
}