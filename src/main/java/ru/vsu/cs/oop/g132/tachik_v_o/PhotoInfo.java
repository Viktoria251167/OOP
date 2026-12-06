package ru.vsu.cs.oop.g132.tachik_v_o;

import java.nio.file.Path;
import java.time.LocalDateTime;

public class PhotoInfo {
    private Path path;
    private long size;
    private String hash;
    private LocalDateTime date;

    public PhotoInfo(Path path, long size, String hash, LocalDateTime date) {
        this.path = path;
        this.size = size;
        this.hash = hash;
        this.date = date;
    }

    public Path getPath() {
        return path;
    }

    public long getSize() {
        return size;
    }

    public String getHash() {
        return hash;
    }

    public LocalDateTime getDate() {
        return date;
    }
}