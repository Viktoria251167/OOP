package ru.vsu.cs.oop.g132.tachik_v_o;

import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Arrays;

public class PhotoMetaReader {

    public PhotoInfo readInfo(Path file) throws Exception {
        long size = Files.size(file);

        Instant lastMod = Files.getLastModifiedTime(file).toInstant();
        LocalDateTime date = LocalDateTime.ofInstant(lastMod, ZoneId.systemDefault());

        byte[] bytes = Files.readAllBytes(file);
        String hash = size + "_" + Arrays.hashCode(bytes);

        return new PhotoInfo(file, size, hash, date);
    }
}