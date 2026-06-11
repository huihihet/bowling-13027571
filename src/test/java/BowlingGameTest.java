import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BowlingGameTest {

    private BowlingGame game;

    @BeforeEach
    void setUp() {
        game = new BowlingGame();
    }

    @Test
    @DisplayName("모든 투구가 0점이면 총점은 0이다")
    void gutterGame() {
        rollMany(20, 0);

        assertEquals(0, game.score());
    }

    @Test
    @DisplayName("모든 투구가 1점이면 총점은 20이다")
    void allOnes() {
        rollMany(20, 1);

        assertEquals(20, game.score());
    }

    private void rollMany(int times, int pins) {
        for (int i = 0; i < times; i++) {
            game.roll(pins);
        }
    }
}
