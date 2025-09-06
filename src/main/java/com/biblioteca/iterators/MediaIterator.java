package com.biblioteca.iterators;

import com.biblioteca.models.Media;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

public class MediaIterator implements Iterator<Media> {
    private List<Media> mediaList;
    private int currentIndex;
    private Predicate<Media> filter;

    public MediaIterator(List<Media> mediaList) {
        this(mediaList, null);
    }

    public MediaIterator(List<Media> mediaList, Predicate<Media> filter) {
        this.mediaList = mediaList;
        this.filter = filter;
        this.currentIndex = 0;
        moveToNext();
    }

    @Override
    public boolean hasNext() {
        return currentIndex < mediaList.size();
    }

    @Override
    public Media next() {
        if (!hasNext()) {
            throw new java.util.NoSuchElementException("Nessun elemento successivo");
        }
        
        Media current = mediaList.get(currentIndex);
        currentIndex++;
        moveToNext();
        return current;
    }

    private void moveToNext() {
        if (filter == null) return;
        
        while (currentIndex < mediaList.size() && !filter.test(mediaList.get(currentIndex))) {
            currentIndex++;
        }
    }

    public static MediaIterator availableOnly(List<Media> mediaList) {
        return new MediaIterator(mediaList, Media::isAvailable);
    }

    public static MediaIterator byGenre(List<Media> mediaList, String genre) {
        return new MediaIterator(mediaList, 
            media -> media.getGenre().equalsIgnoreCase(genre));
    }

    public static MediaIterator byType(List<Media> mediaList, String type) {
        return new MediaIterator(mediaList, 
            media -> media.getMediaType().equalsIgnoreCase(type));
    }
}