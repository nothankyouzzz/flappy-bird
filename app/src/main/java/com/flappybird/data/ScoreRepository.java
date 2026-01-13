package com.flappybird.data;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class ScoreRepository {
    private static final long MAX_SCORE_FILE_BYTES = 64L;
    private final Path filePath;

    public ScoreRepository() {
        this(Paths.get(System.getProperty("user.home"), ".flappybird", "highscore.txt"));
    }

    public ScoreRepository(Path filePath) {
        this.filePath = filePath;
    }

    public int load() {
        if (filePath == null || !Files.exists(filePath, LinkOption.NOFOLLOW_LINKS)) {
            return 0;
        }
        try {
            if (Files.isSymbolicLink(filePath) || !Files.isRegularFile(filePath, LinkOption.NOFOLLOW_LINKS)) {
                return 0;
            }
            if (Files.size(filePath) > MAX_SCORE_FILE_BYTES) {
                return 0;
            }
            String content = Files.readString(filePath, StandardCharsets.UTF_8).trim();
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
        Path tempFile = null;
        try {
            Path parent = filePath.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }
            if (Files.exists(filePath, LinkOption.NOFOLLOW_LINKS)) {
                if (Files.isSymbolicLink(filePath) || !Files.isRegularFile(filePath, LinkOption.NOFOLLOW_LINKS)) {
                    return;
                }
            }
            tempFile = parent == null
                    ? Files.createTempFile("highscore", ".tmp")
                    : Files.createTempFile(parent, "highscore", ".tmp");
            Files.writeString(tempFile, Integer.toString(sanitized), StandardCharsets.UTF_8);
            try {
                Files.move(
                        tempFile,
                        filePath,
                        StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE);
            } catch (IOException ex) {
                Files.move(tempFile, filePath, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException ex) {
            // Ignore persistence failures to keep gameplay responsive.
            if (tempFile != null) {
                try {
                    Files.deleteIfExists(tempFile);
                } catch (IOException ignored) {
                    // Best-effort cleanup only.
                }
            }
        }
    }
}
