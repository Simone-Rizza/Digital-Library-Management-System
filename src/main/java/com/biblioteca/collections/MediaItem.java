package com.biblioteca.collections;

import com.biblioteca.models.Media;
import java.util.List;
import java.util.ArrayList;

public class MediaItem implements LibraryComponent {
    private Media media;

    public MediaItem(Media media) {
        this.media = media;
    }

    @Override
    public void add(LibraryComponent component) {
        throw new UnsupportedOperationException("Non puoi aggiungere componenti ad un elemento media");
    }

    @Override
    public void remove(LibraryComponent component) {
        throw new UnsupportedOperationException("Non puoi rimuovere componenti da un elemento media");
    }

    @Override
    public List<Media> getMedia() {
        List<Media> mediaList = new ArrayList<>();
        mediaList.add(media);
        return mediaList;
    }

    @Override
    public String getName() {
        return media.getTitle();
    }

    @Override
    public int getSize() {
        return 1;
    }

    @Override
    public void display(int depth) {
        System.out.println("  ".repeat(depth) + "- " + media.toString());
    }

    public Media getMediaObject() {
        return media;
    }
}