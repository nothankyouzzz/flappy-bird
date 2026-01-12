package com.flappybird.data;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import com.flappybird.data.ScoreRepository;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ScoreRepositoryTest {
    @TempDir
    Path tempDir;

    @Test
    void loadReturnsZeroWhenMissing() {
        ScoreRepository repository = new ScoreRepository(tempDir.resolve("missing.txt"));
        assertEquals(0, repository.load());
    }

    @Test
    void saveThenLoadReturnsStoredValue() {
        Path filePath = tempDir.resolve("score.txt");
        ScoreRepository repository = new ScoreRepository(filePath);
        repository.save(12);
        assertEquals(12, repository.load());
    }

    @Test
    void loadReturnsZeroWhenFileTooLarge() throws IOException {
        Path filePath = tempDir.resolve("huge.txt");
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < 256; i++) {
            builder.append('9');
        }
        Files.writeString(filePath, builder.toString());

        ScoreRepository repository = new ScoreRepository(filePath);

        assertEquals(0, repository.load());
    }
}
