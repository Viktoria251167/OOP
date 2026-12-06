package ru.vsu.cs.oop.g132.tachik_v_o;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

public class GalleryOptimizer {

    private PhotoMetaReader reader = new PhotoMetaReader();

    public void optimize(String sourceFolder, String resultFolder, boolean deleteDuplicates) throws Exception {
        File dir = new File(sourceFolder);
        if (!dir.exists() || !dir.isDirectory()) {
            System.out.println("Папка не найдена!");
            return;
        }

        File[] files = dir.listFiles();
        if (files == null) {
            return;
        }

        List<String> seenHashes = new ArrayList<>();
        List<PhotoInfo> uniquePhotos = new ArrayList<>();
        int dupCount = 0;

        for (File file : files) {
            if (!file.isFile() || !isPhoto(file.getName())) {
                continue;
            }

            PhotoInfo info = reader.readInfo(file.toPath());

            if (seenHashes.contains(info.getHash())) {
                dupCount++;
                if (deleteDuplicates) {
                    file.delete();
                    System.out.println("Удалил дубликат: " + file.getName());
                } else {
                    System.out.println("Нашёл дубликат: " + file.getName());
                }
            } else {
                seenHashes.add(info.getHash());
                uniquePhotos.add(info);
            }
        }

        int savedCount = 0;
        for (PhotoInfo photo : uniquePhotos) {
            int year = photo.getDate().getYear();
            int month = photo.getDate().getMonthValue();

            String monthStr = (month < 10) ? ("0" + month) : String.valueOf(month);
            Path folder = Path.of(resultFolder, String.valueOf(year), monthStr);
            Files.createDirectories(folder);

            Path dest = folder.resolve(photo.getPath().getFileName());
            Files.copy(photo.getPath(), dest, StandardCopyOption.REPLACE_EXISTING);
            savedCount++;

            System.out.println("Разложил: " + photo.getPath().getFileName() + " -> " + year + "/" + monthStr);
        }

        System.out.println("Готово! Дубликатов: " + dupCount + ", разложено фото: " + savedCount);
    }

    private boolean isPhoto(String name) {
        String s = name.toLowerCase();
        return s.endsWith(".jpg") || s.endsWith(".jpeg") || s.endsWith(".png");
    }
}