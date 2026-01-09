package com.flappybird;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;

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
}
