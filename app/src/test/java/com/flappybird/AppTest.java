package com.flappybird;

import org.junit.jupiter.api.Test;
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
