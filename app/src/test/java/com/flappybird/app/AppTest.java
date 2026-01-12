package com.flappybird.app;

import org.junit.jupiter.api.Test;
import com.flappybird.model.GameConfig;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {
    @Test
    void configHasValidDimensions() {
        assertTrue(GameConfig.WIDTH > 0, "width should be positive");
        assertTrue(GameConfig.HEIGHT > 0, "height should be positive");
    }

    @Test
    void configHasTitle() {
        assertNotNull(GameConfig.TITLE, "title should be set");
        assertFalse(GameConfig.TITLE.isBlank(), "title should not be blank");
    }
}
