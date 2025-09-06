package com.biblioteca.collections;

import com.biblioteca.models.Media;
import java.util.List;

public interface LibraryComponent {
    void add(LibraryComponent component);
    void remove(LibraryComponent component);
    List<Media> getMedia();
    String getName();
    int getSize();
    void display(int depth);
}