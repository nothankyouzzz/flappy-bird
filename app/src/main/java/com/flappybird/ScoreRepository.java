package com.flappybird;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class ScoreRepository {
    private final Path filePath;

    public ScoreRepository() {
        this(Paths.get(System.getProperty("user.home"), ".flappybird", "highscore.txt"));
    }

    public ScoreRepository(Path filePath) {
        this.filePath = filePath;
    }

    public int load() {
        if (filePath == null || !Files.exists(filePath)) {
            return 0;
        }
        try {
            String content = Files.readString(filePath).trim();
            if (content.isEmpty()) {
                return 0;
            }
            int parsed = Integer.parseInt(content);
            return Math.max(parsed, 0);
        } catch (IOException | NumberFormatException ex) {
            return 0;
        }
    }

    public void save(int highScore) {
        if (filePath == null) {
            return;
        }
        int sanitized = Math.max(highScore, 0);
        try {
            Path parent = filePath.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            Files.writeString(filePath, Integer.toString(sanitized));
        } catch (IOException ex) {
            // Ignore persistence failures to keep gameplay responsive.
        }
    }
}
